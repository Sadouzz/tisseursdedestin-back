package com.maister.tisseursdedestin.features.auth.service;

import com.maister.tisseursdedestin.features.auth.dto.request.LoginRequest;
import com.maister.tisseursdedestin.features.auth.dto.request.RefreshTokenRequest;
import com.maister.tisseursdedestin.features.auth.dto.request.RegisterRequest;
import com.maister.tisseursdedestin.features.auth.dto.response.AuthResponse;
import com.maister.tisseursdedestin.features.user.data.entity.User;
import com.maister.tisseursdedestin.features.user.data.enums.Role;
import com.maister.tisseursdedestin.features.user.data.enums.StatutValidation;
import com.maister.tisseursdedestin.features.user.dto.response.UserListResponse;
import com.maister.tisseursdedestin.features.user.repository.UserRepository;
import com.maister.tisseursdedestin.security.JwtUtil;
import com.maister.tisseursdedestin.shared.exception.ResourceAlreadyExistsException;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import com.maister.tisseursdedestin.shared.exception.UnauthorizedException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username().trim(), request.password())
        );

        User user = (User) authentication.getPrincipal();
        String accessToken = jwtUtil.generateToken(user.getUsername());
        String refreshToken = jwtUtil.generateRefreshToken(user.getUsername());

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .user(UserListResponse.from(user))
                .build();
    }

    @Transactional
    @Override
    public AuthResponse register(RegisterRequest request) {
        String username = request.username().trim();
        String email = request.email().trim().toLowerCase();
        String phone = request.phone().trim();

        if (userRepository.existsByUsername(username)) {
            throw new ResourceAlreadyExistsException("Ce nom d'utilisateur est déjà utilisé");
        }
        if (userRepository.existsByEmail(email)) {
            throw new ResourceAlreadyExistsException("Cette adresse email est déjà utilisée");
        }
        if (userRepository.existsByPhone(phone)) {
            throw new ResourceAlreadyExistsException("Ce numéro de téléphone est déjà utilisé");
        }

        Role assignedRole = (request.role() != null) ? request.role() : Role.ECOLE;

        User user = User.builder()
                .firstName(request.firstName().trim())
                .lastName(request.lastName().trim())
                .username(username)
                .email(email)
                .phone(phone)
                .password(passwordEncoder.encode(request.password()))
                .role(assignedRole)
                .statutValidation(StatutValidation.EN_ATTENTE)
                .enabled(true)
                .build();

        User savedUser = userRepository.save(user);

        String accessToken = jwtUtil.generateToken(savedUser.getUsername());
        String refreshToken = jwtUtil.generateRefreshToken(savedUser.getUsername());

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .user(UserListResponse.from(savedUser))
                .build();
    }

    @Override
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        String token = request.refreshToken();
        if (!jwtUtil.isRefreshToken(token)) {
            throw new UnauthorizedException("Refresh token invalide ou expiré");
        }

        String username = jwtUtil.getUsernameFromToken(token);
        User user = userRepository.findFirstByUsernameOrEmail(username, username)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé : " + username));

        if (!user.isEnabled()) {
            throw new UnauthorizedException("Ce compte utilisateur est désactivé");
        }

        String newAccessToken = jwtUtil.generateToken(user.getUsername());
        String newRefreshToken = jwtUtil.generateRefreshToken(user.getUsername());

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken)
                .tokenType("Bearer")
                .user(UserListResponse.from(user))
                .build();
    }
}
