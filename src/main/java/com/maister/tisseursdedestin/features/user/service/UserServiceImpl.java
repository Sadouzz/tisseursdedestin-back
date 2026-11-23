package com.maister.tisseursdedestin.features.user.service;

import com.maister.tisseursdedestin.features.user.data.entity.User;
import com.maister.tisseursdedestin.features.user.data.enums.StatutValidation;
import com.maister.tisseursdedestin.features.user.dto.request.UserUpdateRequest;
import com.maister.tisseursdedestin.features.user.dto.response.CreateUserResponse;
import com.maister.tisseursdedestin.features.user.repository.UserRepository;
import com.maister.tisseursdedestin.shared.exception.BadRequestException;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import com.maister.tisseursdedestin.shared.exception.UnauthorizedException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    @Override
    public CreateUserResponse saveUser(User user) {
        userRepository.save(user);
        return new CreateUserResponse(user.getUsername());
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Transactional
    @Override
    public User updateUser(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'id : " + id));

        if (request.phone() != null) user.setPhone(request.phone());
        if (request.firstName() != null) user.setFirstName(request.firstName());
        if (request.lastName() != null) user.setLastName(request.lastName());
        if (request.email() != null) user.setEmail(request.email());
        if (request.avatarUrl() != null) {
            user.setAvatarUrl(request.avatarUrl().isBlank() ? null : request.avatarUrl());
        }
        if (request.role() != null) user.setRole(request.role());
        if (request.statutValidation() != null) user.setStatutValidation(request.statutValidation());

        return userRepository.save(user);
    }

    @Transactional
    @Override
    public User updateValidationStatus(Long id, StatutValidation statutValidation) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'id : " + id));
        user.setStatutValidation(statutValidation);
        return userRepository.save(user);
    }

    @Transactional
    @Override
    public void archiveUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'id : " + id));
        user.setEnabled(false);
        userRepository.save(user);
    }

    @Transactional
    @Override
    public void unarchiveUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'id : " + id));
        user.setEnabled(true);
        userRepository.save(user);
    }

    @Transactional
    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Utilisateur non trouvé avec l'id : " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByPhone(String phone) {
        return userRepository.existsByPhone(phone);
    }

    @Override
    public Optional<User> findByUsernameOrEmail(String username, String email) {
        return userRepository.findFirstByUsernameOrEmail(username, email);
    }

    @Override
    public List<User> searchUsers(String keyword) {
        return userRepository.searchUsers(keyword);
    }

    @Override
    public Page<User> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return userRepository.findAll(pageable);
    }

    @Override
    public Page<User> searchUsers(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        if (keyword != null && !keyword.trim().isEmpty()) {
            return userRepository.searchUsers(keyword.trim(), pageable);
        }
        return userRepository.findAll(pageable);
    }

    @Override
    public User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getName())) {
            throw new UnauthorizedException("Utilisateur non authentifié");
        }
        String username = auth.getName();
        return userRepository.findFirstByUsername(username)
                .or(() -> userRepository.findFirstByEmail(username))
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur connecté introuvable : " + username));
    }

    @Transactional
    @Override
    public User updateCurrentUser(UserUpdateRequest request) {
        User user = getCurrentUser();
        if (request.phone() != null) user.setPhone(request.phone());
        if (request.firstName() != null) user.setFirstName(request.firstName());
        if (request.lastName() != null) user.setLastName(request.lastName());
        if (request.email() != null) user.setEmail(request.email());
        if (request.avatarUrl() != null) {
            user.setAvatarUrl(request.avatarUrl().isBlank() ? null : request.avatarUrl());
        }
        return userRepository.save(user);
    }

    @Transactional
    @Override
    public void changePasswordForCurrentUser(String oldPassword, String newPassword) {
        User user = getCurrentUser();
        if (oldPassword == null || !passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new BadRequestException("Ancien mot de passe incorrect");
        }
        if (newPassword == null || newPassword.trim().length() < 6) {
            throw new BadRequestException("Le nouveau mot de passe doit comporter au moins 6 caractères");
        }
        user.setPassword(passwordEncoder.encode(newPassword.trim()));
        userRepository.save(user);
    }

    @Transactional
    @Override
    public User toggleUserStatus(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'id : " + id));
        user.setEnabled(!user.isEnabled());
        return userRepository.save(user);
    }
}
