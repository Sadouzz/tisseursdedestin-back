package com.maister.tisseursdedestin.features.ecole.service;

import com.maister.tisseursdedestin.features.auth.dto.response.AuthResponse;
import com.maister.tisseursdedestin.features.ecole.data.entity.Ecole;
import com.maister.tisseursdedestin.features.ecole.data.enums.StatutValidationEcole;
import com.maister.tisseursdedestin.features.ecole.dto.request.EcoleActivationRequest;
import com.maister.tisseursdedestin.features.ecole.dto.request.EcoleRequest;
import com.maister.tisseursdedestin.features.ecole.dto.response.EcoleResponse;
import com.maister.tisseursdedestin.features.ecole.repository.EcoleRepository;
import com.maister.tisseursdedestin.features.user.data.entity.User;
import com.maister.tisseursdedestin.features.user.data.enums.Role;
import com.maister.tisseursdedestin.features.user.data.enums.StatutValidation;
import com.maister.tisseursdedestin.features.user.dto.response.UserListResponse;
import com.maister.tisseursdedestin.features.user.repository.UserRepository;
import com.maister.tisseursdedestin.security.JwtUtil;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EcoleServiceImpl implements EcoleService {

    private final EcoleRepository ecoleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    @Override
    public EcoleResponse create(EcoleRequest request) {
        StatutValidationEcole statut = request.statutValidation() != null
                ? request.statutValidation()
                : StatutValidationEcole.EN_ATTENTE;

        Ecole ecole = Ecole.builder()
                .nom(request.nom().trim())
                .typeEtablissement(request.typeEtablissement())
                .ville(request.ville())
                .adresse(request.adresse())
                .niveaux(request.niveaux())
                .filieres(request.filieres())
                .nombreEleves(request.nombreEleves())
                .nomReferent(request.nomReferent())
                .fonctionReferent(request.fonctionReferent())
                .emailContact(request.emailContact())
                .telephone(request.telephone())
                .avatarUrl(request.avatarUrl() != null && !request.avatarUrl().isBlank() ? request.avatarUrl() : null)
                .origine(request.origine())
                .notifRappelJ2(request.notifRappelJ2() == null || request.notifRappelJ2())
                .notifReponseIntervenant(request.notifReponseIntervenant() == null || request.notifReponseIntervenant())
                .notifResumeHebdo(request.notifResumeHebdo() != null && request.notifResumeHebdo())
                .statutValidation(statut)
                .compteActive(false)
                .build();

        if (statut == StatutValidationEcole.VALIDE) {
            assignNewInvitationToken(ecole);
        }

        return EcoleResponse.from(ecoleRepository.save(ecole));
    }

    @Override
    public List<EcoleResponse> getAll() {
        return ecoleRepository.findAll().stream().map(EcoleResponse::from).toList();
    }

    @Override
    public Page<EcoleResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return ecoleRepository.findAll(pageable).map(EcoleResponse::from);
    }

    @Override
    public EcoleResponse getById(Long id) {
        Ecole ecole = ecoleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("École non trouvée avec l'id : " + id));
        return EcoleResponse.from(ecole);
    }

    @Transactional
    @Override
    public EcoleResponse update(Long id, EcoleRequest request) {
        Ecole ecole = ecoleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("École non trouvée avec l'id : " + id));
        if (request.nom() != null) ecole.setNom(request.nom().trim());
        if (request.typeEtablissement() != null) ecole.setTypeEtablissement(request.typeEtablissement());
        if (request.ville() != null) ecole.setVille(request.ville());
        if (request.adresse() != null) ecole.setAdresse(request.adresse());
        if (request.niveaux() != null) ecole.setNiveaux(request.niveaux());
        if (request.filieres() != null) ecole.setFilieres(request.filieres());
        if (request.nombreEleves() != null) ecole.setNombreEleves(request.nombreEleves());
        if (request.nomReferent() != null) ecole.setNomReferent(request.nomReferent());
        if (request.fonctionReferent() != null) ecole.setFonctionReferent(request.fonctionReferent());
        if (request.emailContact() != null) ecole.setEmailContact(request.emailContact());
        if (request.telephone() != null) ecole.setTelephone(request.telephone());
        if (request.avatarUrl() != null) {
            ecole.setAvatarUrl(request.avatarUrl().isBlank() ? null : request.avatarUrl());
        }
        if (request.origine() != null) ecole.setOrigine(request.origine());
        if (request.notifRappelJ2() != null) ecole.setNotifRappelJ2(request.notifRappelJ2());
        if (request.notifReponseIntervenant() != null) ecole.setNotifReponseIntervenant(request.notifReponseIntervenant());
        if (request.notifResumeHebdo() != null) ecole.setNotifResumeHebdo(request.notifResumeHebdo());
        if (request.statutValidation() != null) {
            ecole.setStatutValidation(request.statutValidation());
            if (request.statutValidation() == StatutValidationEcole.VALIDE
                    && !ecole.isCompteActive()
                    && (ecole.getInvitationToken() == null || ecole.getInvitationToken().isBlank())) {
                assignNewInvitationToken(ecole);
            }
        }
        return EcoleResponse.from(ecoleRepository.save(ecole));
    }

    @Transactional
    @Override
    public EcoleResponse genererInvitation(Long id) {
        Ecole ecole = ecoleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("École non trouvée avec l'id : " + id));
        ecole.setStatutValidation(StatutValidationEcole.VALIDE);
        ecole.setCompteActive(false);
        assignNewInvitationToken(ecole);
        return EcoleResponse.from(ecoleRepository.save(ecole));
    }

    @Override
    public EcoleResponse getByInvitationToken(String token) {
        Ecole ecole = resolveValidInvitation(token);
        return EcoleResponse.from(ecole);
    }

    @Transactional
    @Override
    public AuthResponse activerCompte(String token, EcoleActivationRequest request) {
        Ecole ecole = resolveValidInvitation(token);

        if (request.nom() != null && !request.nom().isBlank()) ecole.setNom(request.nom().trim());
        if (request.niveaux() != null) ecole.setNiveaux(request.niveaux());
        if (request.filieres() != null) ecole.setFilieres(request.filieres());
        if (request.nomReferent() != null && !request.nomReferent().isBlank()) {
            ecole.setNomReferent(request.nomReferent().trim());
        }
        if (request.telephone() != null && !request.telephone().isBlank()) {
            ecole.setTelephone(request.telephone().trim());
        }
        if (request.emailContact() != null && !request.emailContact().isBlank()) {
            ecole.setEmailContact(request.emailContact().trim().toLowerCase());
        }

        String email = (ecole.getEmailContact() != null && !ecole.getEmailContact().isBlank())
                ? ecole.getEmailContact().trim().toLowerCase()
                : "ecole." + ecole.getId() + "@tisseursdedestin.sn";
        ecole.setEmailContact(email);

        String referent = (ecole.getNomReferent() != null && !ecole.getNomReferent().isBlank())
                ? ecole.getNomReferent().trim()
                : ecole.getNom();
        String[] parts = referent.split("\\s+", 2);
        String firstName = parts[0];
        String lastName = parts.length > 1 ? parts[1] : ecole.getNom();

        User user = userRepository.findFirstByUsernameOrEmail(email, email).orElse(null);
        if (user == null) {
            String baseUsername = email.contains("@") ? email.substring(0, email.indexOf('@')) : "ecole" + ecole.getId();
            baseUsername = baseUsername.replaceAll("[^a-zA-Z0-9._-]", "");
            if (baseUsername.isBlank()) baseUsername = "ecole" + ecole.getId();
            String username = baseUsername;
            int suffix = 1;
            while (userRepository.existsByUsername(username)) {
                username = baseUsername + suffix++;
            }

            String phone = (ecole.getTelephone() != null && !ecole.getTelephone().isBlank())
                    ? ecole.getTelephone().replaceAll("\\s+", "")
                    : "77000" + String.format("%04d", ecole.getId() % 10000);
            if (userRepository.existsByPhone(phone)) {
                phone = "77" + String.format("%07d", Math.abs((email + ecole.getId()).hashCode()) % 10_000_000);
            }

            user = User.builder()
                    .firstName(firstName)
                    .lastName(lastName)
                    .username(username)
                    .email(email)
                    .phone(phone)
                    .password(passwordEncoder.encode(request.password()))
                    .role(Role.ECOLE)
                    .statutValidation(StatutValidation.VALIDE)
                    .enabled(true)
                    .build();
        } else {
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setPassword(passwordEncoder.encode(request.password()));
            user.setRole(Role.ECOLE);
            user.setStatutValidation(StatutValidation.VALIDE);
            user.setEnabled(true);
        }

        User savedUser = userRepository.save(user);

        ecole.setStatutValidation(StatutValidationEcole.VALIDE);
        ecole.setCompteActive(true);
        ecole.setInvitationToken(null);
        ecole.setInvitationExpiresAt(null);
        ecoleRepository.save(ecole);

        String accessToken = jwtUtil.generateToken(savedUser.getUsername());
        String refreshToken = jwtUtil.generateRefreshToken(savedUser.getUsername());

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .user(UserListResponse.from(savedUser))
                .build();
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!ecoleRepository.existsById(id)) {
            throw new ResourceNotFoundException("École non trouvée avec l'id : " + id);
        }
        ecoleRepository.deleteById(id);
    }

    private void assignNewInvitationToken(Ecole ecole) {
        ecole.setInvitationToken(UUID.randomUUID().toString());
        ecole.setInvitationExpiresAt(LocalDateTime.now().plusDays(14));
    }

    private Ecole resolveValidInvitation(String token) {
        if (token == null || token.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Lien d'invitation manquant.");
        }
        Ecole ecole = ecoleRepository.findByInvitationToken(token.trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Ce lien d'invitation est invalide ou a déjà été utilisé."
                ));
        if (ecole.isCompteActive()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Le compte de cet établissement a déjà été activé."
            );
        }
        if (ecole.getInvitationExpiresAt() != null && ecole.getInvitationExpiresAt().isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(
                    HttpStatus.GONE,
                    "Ce lien d'invitation a expiré. Demandez un nouveau lien à la Fondation."
            );
        }
        return ecole;
    }
}
