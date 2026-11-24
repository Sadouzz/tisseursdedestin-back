package com.maister.tisseursdedestin.features.accordparental.service;

import com.maister.tisseursdedestin.features.accordparental.data.entity.AccordParental;
import com.maister.tisseursdedestin.features.accordparental.data.enums.FormeAccordParental;
import com.maister.tisseursdedestin.features.accordparental.data.enums.StatutAccordParental;
import com.maister.tisseursdedestin.features.accordparental.dto.request.AccordParentalRequest;
import com.maister.tisseursdedestin.features.accordparental.dto.request.ParentSignatureRequest;
import com.maister.tisseursdedestin.features.accordparental.dto.response.AccordParentalResponse;
import com.maister.tisseursdedestin.features.accordparental.repository.AccordParentalRepository;
import com.maister.tisseursdedestin.features.eleve.data.entity.Eleve;
import com.maister.tisseursdedestin.features.eleve.repository.EleveRepository;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccordParentalServiceImpl implements AccordParentalService {

    private final AccordParentalRepository accordParentalRepository;
    private final EleveRepository eleveRepository;

    @Transactional
    @Override
    public AccordParentalResponse create(AccordParentalRequest request) {
        if (request.eleveId() != null) {
            return upsertForEleve(request.eleveId(), request);
        }
        StatutAccordParental statut = request.statut() != null ? request.statut() : StatutAccordParental.NON_RECUEILLI;
        AccordParental accord = AccordParental.builder()
                .eleveNom(request.eleveNom())
                .eleveClasse(request.eleveClasse())
                .ecoleNom(request.ecoleNom())
                .nomParent(request.nomParent())
                .telephoneParent(request.telephoneParent())
                .statut(statut)
                .forme(request.forme() != null ? request.forme() : FormeAccordParental.DOCUMENT)
                .documentUrl(request.documentUrl())
                .signToken(generateToken())
                .commentaire(request.commentaire())
                .dateRecueil(resolveDateRecueil(statut, request.dateRecueil()))
                .build();
        return AccordParentalResponse.from(accordParentalRepository.save(accord));
    }

    @Override
    public List<AccordParentalResponse> getAll() {
        return accordParentalRepository.findAll().stream().map(AccordParentalResponse::from).toList();
    }

    @Override
    public Page<AccordParentalResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return accordParentalRepository.findAll(pageable).map(AccordParentalResponse::from);
    }

    @Override
    public AccordParentalResponse getById(Long id) {
        AccordParental accord = accordParentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Accord parental non trouvé avec l'id : " + id));
        return AccordParentalResponse.from(accord);
    }

    @Override
    public AccordParentalResponse getByEleveId(Long eleveId) {
        AccordParental accord = accordParentalRepository.findByEleveId(eleveId)
                .orElseThrow(() -> new ResourceNotFoundException("Aucun accord parental trouvé pour l'élève : " + eleveId));
        return AccordParentalResponse.from(accord);
    }

    @Transactional
    @Override
    public AccordParentalResponse upsertForEleve(Long eleveId, AccordParentalRequest request) {
        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new ResourceNotFoundException("Élève non trouvé avec l'id : " + eleveId));

        AccordParental accord = accordParentalRepository.findByEleveId(eleveId)
                .orElseGet(() -> AccordParental.builder()
                        .eleveId(eleveId)
                        .signToken(generateToken())
                        .build());

        StatutAccordParental statut = request.statut() != null
                ? request.statut()
                : (accord.getStatut() != null ? accord.getStatut() : StatutAccordParental.NON_RECUEILLI);

        accord.setEleveId(eleveId);
        accord.setEleveNom(eleve.getPrenom() + " " + eleve.getNom());
        accord.setEleveClasse(eleve.getClasse());
        if (request.ecoleNom() != null && !request.ecoleNom().isBlank()) {
            accord.setEcoleNom(request.ecoleNom());
        }
        if (request.nomParent() != null) {
            accord.setNomParent(request.nomParent());
        }
        if (request.telephoneParent() != null) {
            accord.setTelephoneParent(request.telephoneParent());
        }
        accord.setStatut(statut);
        if (request.forme() != null) {
            accord.setForme(request.forme());
        } else if (accord.getForme() == null) {
            accord.setForme(FormeAccordParental.DOCUMENT);
        }
        if (request.documentUrl() != null) {
            accord.setDocumentUrl(request.documentUrl());
        }
        if (request.commentaire() != null) {
            accord.setCommentaire(request.commentaire());
        }
        if (accord.getSignToken() == null || accord.getSignToken().isBlank()) {
            accord.setSignToken(generateToken());
        }
        accord.setDateRecueil(resolveDateRecueil(statut, request.dateRecueil() != null ? request.dateRecueil() : accord.getDateRecueil()));

        AccordParental saved = accordParentalRepository.save(accord);
        syncEleveConsent(eleve, statut);
        return AccordParentalResponse.from(saved);
    }

    @Transactional
    @Override
    public AccordParentalResponse genererLienSignature(Long eleveId, String ecoleNom) {
        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new ResourceNotFoundException("Élève non trouvé avec l'id : " + eleveId));

        AccordParental accord = accordParentalRepository.findByEleveId(eleveId)
                .orElseGet(() -> AccordParental.builder()
                        .eleveId(eleveId)
                        .statut(eleve.isConsentementOk() ? StatutAccordParental.RECUEILLI : StatutAccordParental.NON_RECUEILLI)
                        .forme(FormeAccordParental.NUMERIQUE)
                        .build());

        accord.setEleveNom(eleve.getPrenom() + " " + eleve.getNom());
        accord.setEleveClasse(eleve.getClasse());
        if (ecoleNom != null && !ecoleNom.isBlank()) {
            accord.setEcoleNom(ecoleNom);
        }
        if (accord.getTelephoneParent() == null || accord.getTelephoneParent().isBlank()) {
            accord.setTelephoneParent(eleve.getTelephone());
        }
        if (accord.getSignToken() == null || accord.getSignToken().isBlank()) {
            accord.setSignToken(generateToken());
        }
        return AccordParentalResponse.from(accordParentalRepository.save(accord));
    }

    @Override
    public AccordParentalResponse getBySignToken(String token) {
        AccordParental accord = accordParentalRepository.findBySignToken(token)
                .orElseThrow(() -> new ResourceNotFoundException("Lien d'accord parental introuvable ou expiré."));
        return AccordParentalResponse.from(accord);
    }

    @Transactional
    @Override
    public AccordParentalResponse signerParParent(String token, ParentSignatureRequest request) {
        AccordParental accord = accordParentalRepository.findBySignToken(token)
                .orElseThrow(() -> new ResourceNotFoundException("Lien d'accord parental introuvable ou expiré."));

        StatutAccordParental nextStatut = Boolean.TRUE.equals(request.accepte())
                ? StatutAccordParental.RECUEILLI
                : StatutAccordParental.REFUSE;

        accord.setNomParent(request.nomParent().trim());
        if (request.telephoneParent() != null && !request.telephoneParent().isBlank()) {
            accord.setTelephoneParent(request.telephoneParent().trim());
        }
        accord.setStatut(nextStatut);
        accord.setForme(FormeAccordParental.NUMERIQUE);
        accord.setCommentaire(request.commentaire());
        accord.setDateRecueil(LocalDateTime.now());

        AccordParental saved = accordParentalRepository.save(accord);

        if (accord.getEleveId() != null) {
            eleveRepository.findById(accord.getEleveId())
                    .ifPresent(eleve -> syncEleveConsent(eleve, nextStatut));
        }

        return AccordParentalResponse.from(saved);
    }

    @Transactional
    @Override
    public AccordParentalResponse update(Long id, AccordParentalRequest request) {
        AccordParental accord = accordParentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Accord parental non trouvé avec l'id : " + id));
        if (request.eleveId() != null) {
            accord.setEleveId(request.eleveId());
        }
        if (request.eleveNom() != null) {
            accord.setEleveNom(request.eleveNom());
        }
        if (request.eleveClasse() != null) {
            accord.setEleveClasse(request.eleveClasse());
        }
        if (request.ecoleNom() != null) {
            accord.setEcoleNom(request.ecoleNom());
        }
        accord.setNomParent(request.nomParent());
        accord.setTelephoneParent(request.telephoneParent());
        if (request.statut() != null) {
            accord.setStatut(request.statut());
        }
        accord.setForme(request.forme());
        accord.setDocumentUrl(request.documentUrl());
        accord.setCommentaire(request.commentaire());
        accord.setDateRecueil(resolveDateRecueil(accord.getStatut(), request.dateRecueil()));

        AccordParental saved = accordParentalRepository.save(accord);
        if (saved.getEleveId() != null) {
            eleveRepository.findById(saved.getEleveId())
                    .ifPresent(eleve -> syncEleveConsent(eleve, saved.getStatut()));
        }
        return AccordParentalResponse.from(saved);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        AccordParental accord = accordParentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Accord parental non trouvé avec l'id : " + id));
        Long eleveId = accord.getEleveId();
        accordParentalRepository.deleteById(id);
        if (eleveId != null) {
            eleveRepository.findById(eleveId)
                    .ifPresent(eleve -> syncEleveConsent(eleve, StatutAccordParental.NON_RECUEILLI));
        }
    }

    private void syncEleveConsent(Eleve eleve, StatutAccordParental statut) {
        eleve.setConsentementOk(statut == StatutAccordParental.RECUEILLI);
        eleveRepository.save(eleve);
    }

    private LocalDateTime resolveDateRecueil(StatutAccordParental statut, LocalDateTime requested) {
        if (statut == StatutAccordParental.RECUEILLI || statut == StatutAccordParental.REFUSE) {
            return requested != null ? requested : LocalDateTime.now();
        }
        return null;
    }

    private String generateToken() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
