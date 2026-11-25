package com.maister.tisseursdedestin.config;

import com.maister.tisseursdedestin.features.competence.data.entity.Competence;
import com.maister.tisseursdedestin.features.competence.repository.CompetenceRepository;
import com.maister.tisseursdedestin.features.demande.data.entity.Demande;
import com.maister.tisseursdedestin.features.demande.data.enums.StatutDemande;
import com.maister.tisseursdedestin.features.demande.repository.DemandeRepository;
import com.maister.tisseursdedestin.features.disponibilite.data.entity.Disponibilite;
import com.maister.tisseursdedestin.features.disponibilite.data.enums.StatutDisponibilite;
import com.maister.tisseursdedestin.features.disponibilite.repository.DisponibiliteRepository;
import com.maister.tisseursdedestin.features.ecole.data.entity.Ecole;
import com.maister.tisseursdedestin.features.ecole.data.enums.StatutValidationEcole;
import com.maister.tisseursdedestin.features.ecole.repository.EcoleRepository;
import com.maister.tisseursdedestin.features.eleve.data.entity.Eleve;
import com.maister.tisseursdedestin.features.eleve.repository.EleveRepository;
import com.maister.tisseursdedestin.features.evaluation.data.entity.Evaluation;
import com.maister.tisseursdedestin.features.evaluation.repository.EvaluationRepository;
import com.maister.tisseursdedestin.features.intervenant.data.entity.Intervenant;
import com.maister.tisseursdedestin.features.jerejef.data.entity.CarteJerejef;
import com.maister.tisseursdedestin.features.jerejef.repository.CarteJerejefRepository;
import com.maister.tisseursdedestin.features.intervenant.data.enums.StatutValidationIntervenant;
import com.maister.tisseursdedestin.features.intervenant.repository.IntervenantRepository;
import com.maister.tisseursdedestin.features.notification.data.entity.Notification;
import com.maister.tisseursdedestin.features.notification.repository.NotificationRepository;
import com.maister.tisseursdedestin.features.rencontre.data.entity.Rencontre;
import com.maister.tisseursdedestin.features.rencontre.data.enums.StatutRencontre;
import com.maister.tisseursdedestin.features.rencontre.repository.RencontreRepository;
import com.maister.tisseursdedestin.features.user.data.entity.User;
import com.maister.tisseursdedestin.features.user.data.enums.Role;
import com.maister.tisseursdedestin.features.user.data.enums.StatutValidation;
import com.maister.tisseursdedestin.features.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

//@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final EcoleRepository ecoleRepository;
    private final IntervenantRepository intervenantRepository;
    private final CompetenceRepository competenceRepository;
    private final DisponibiliteRepository disponibiliteRepository;
    private final DemandeRepository demandeRepository;
    private final RencontreRepository rencontreRepository;
    private final EleveRepository eleveRepository;
    private final EvaluationRepository evaluationRepository;
    private final CarteJerejefRepository carteJerejefRepository;
    private final NotificationRepository notificationRepository;
    private final PasswordEncoder passwordEncoder;
    private final JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) {
        ensureAvatarColumnsAreText();
        seedUserIfAbsent("baila.ndiaye", "baila.ndiaye@gmail.com", "Baila", "Ndiaye", "771002030", Role.INTERVENANT);
        seedUserIfAbsent("helene.lemare", "helene.lemare@lyceeslimamou.edu.sn", "Hélène", "Lemare", "770001234", Role.ECOLE);
        seedUserIfAbsent("samirath.diallo", "samirath@tisseurdudestin.sn", "Samirath", "Diallo", "779008070", Role.FONDATION);
        seedUserIfAbsent("mamadou.diaw", "diaw@mecene.sn", "Mamadou", "Diaw", "778009010", Role.MECENE);

        if (ecoleRepository.count() == 0) {
            ecoleRepository.saveAll(List.of(
                    Ecole.builder()
                            .nom("Lycée Seydina Limamou Laye")
                            .typeEtablissement("Public")
                            .ville("Guédiawaye")
                            .adresse("Route de Pikine, Guédiawaye, Dakar")
                            .niveaux("Lycée")
                            .filieres("S1,S2,L1,L2")
                            .nombreEleves(148)
                            .nomReferent("Hélène Lemare")
                            .fonctionReferent("Responsable de l'orientation")
                            .emailContact("helene.lemare@lyceeslimamou.edu.sn")
                            .telephone("77 000 12 34")
                            .origine("Recommandation")
                            .notifRappelJ2(true)
                            .notifReponseIntervenant(true)
                            .notifResumeHebdo(false)
                            .statutValidation(StatutValidationEcole.VALIDE)
                            .build(),
                    Ecole.builder()
                            .nom("Université Cheikh Anta Diop · ESP Dakar")
                            .typeEtablissement("Université publique")
                            .ville("Dakar-Plateau")
                            .adresse("Avenue Cheikh Anta Diop, Fann, Dakar")
                            .niveaux("Université")
                            .filieres("Informatique & Numérique,Ingénierie & Sciences,Économie-Gestion")
                            .nombreEleves(320)
                            .nomReferent("Pr. Abdoulaye Ndiaye")
                            .fonctionReferent("Directeur de l'insertion professionnelle")
                            .emailContact("insertion@esp.ucad.sn")
                            .telephone("77 320 45 10")
                            .origine("Partenariat universitaire")
                            .notifRappelJ2(true)
                            .notifReponseIntervenant(true)
                            .notifResumeHebdo(true)
                            .statutValidation(StatutValidationEcole.VALIDE)
                            .build()
            ));
        }

        if (competenceRepository.count() == 0) {
            competenceRepository.saveAll(List.of(
                    Competence.builder().libelle("Réseaux mobiles et cybersécurité au quotidien").secteur("Numérique").description("Fonctionnement d'un réseau mobile et prévention des arnaques").build(),
                    Competence.builder().libelle("Gérer un budget, épargner, comprendre un crédit").secteur("Finance").description("Initiation à la gestion financière").build(),
                    Competence.builder().libelle("Les gestes qui sauvent et le métier de soignant").secteur("Santé").description("Premiers secours et orientation médicale").build(),
                    Competence.builder().libelle("Cultiver demain : de la graine à la récolte").secteur("Agriculture").description("Agronomie moderne et culture durable").build(),
                    Competence.builder().libelle("Plaider, négocier : le métier d'avocat").secteur("Droit").description("Prise de parole et métiers du droit").build()
            ));
        }

        if (intervenantRepository.count() == 0) {
            intervenantRepository.saveAll(List.of(
                    Intervenant.builder()
                            .prenom("Baila")
                            .nom("Ndiaye")
                            .email("baila.ndiaye@gmail.com")
                            .metier("Ingénieur réseau")
                            .entreprise("Orange")
                            .secteur("Numérique")
                            .ville("Dakar")
                            .avatarUrl("/images/editorial/atelier-telecom.jpg")
                            .competencesDeclarees("Comprendre comment fonctionne un réseau mobile")
                            .objectifSeance("Comprendre comment un message WhatsApp voyage du téléphone au réseau, et repérer trois arnaques courantes sur Orange Money et les réseaux sociaux.")
                            .etape1Accroche("Question d’ouverture : « Que se passe-t-il quand vous envoyez un message ? » Vote à main levée, puis courte démonstration avec une antenne-relais en maquette.")
                            .etape2Atelier("Atelier en groupes de 5 : repérer les signes d’un faux SMS de remboursement et construire un mot de passe solide. Chaque groupe présente sa trouvaille.")
                            .etape3Echange("Questions libres sur les métiers du numérique à Dakar (ingénieur réseau, développeur, analyste sécurité) et conseils pour les filières après le bac.")
                            .niveauCible("Première")
                            .prerequisLogistiques("projo,net,matos")
                            .effectifMax(30)
                            .precisionsLycee("Arrivée à 08h00 pour installer le matériel.")
                            .fichePubliee(true)
                            .statutValidation(StatutValidationIntervenant.VALIDE)
                            .build(),
                    Intervenant.builder()
                            .prenom("Mariama")
                            .nom("Sow")
                            .email("mariama.sow@banqueatlantique.sn")
                            .metier("Chargée de clientèle")
                            .entreprise("Banque Atlantique")
                            .secteur("Finance")
                            .ville("Dakar")
                            .avatarUrl("/images/editorial/atelier-finance.jpg")
                            .competencesDeclarees("Gérer un budget, épargner, comprendre un crédit")
                            .objectifSeance("Savoir établir un budget simple et comprendre le fonctionnement de l'épargne et du crédit.")
                            .niveauCible("Seconde")
                            .effectifMax(25)
                            .fichePubliee(true)
                            .statutValidation(StatutValidationIntervenant.VALIDE)
                            .build(),
                    Intervenant.builder()
                            .prenom("Ibrahima")
                            .nom("Faye")
                            .email("ibrahima.faye@hopitalprincipal.sn")
                            .metier("Médecin urgentiste")
                            .entreprise("Hôpital Principal de Dakar")
                            .secteur("Santé")
                            .ville("Dakar")
                            .avatarUrl("/images/editorial/atelier-medecine.jpg")
                            .competencesDeclarees("Les gestes qui sauvent et le métier de soignant")
                            .objectifSeance("Maîtriser les premiers gestes d'urgence et découvrir les parcours médicaux et paramédicaux.")
                            .niveauCible("Première")
                            .effectifMax(30)
                            .fichePubliee(true)
                            .statutValidation(StatutValidationIntervenant.VALIDE)
                            .build(),
                    Intervenant.builder()
                            .prenom("Awa")
                            .nom("Diop")
                            .email("awa.diop@sodefitex.sn")
                            .metier("Ingénieure agronome")
                            .entreprise("Sodefitex")
                            .secteur("Agriculture")
                            .ville("Dakar")
                            .avatarUrl("/images/editorial/atelier-agronomie.jpg")
                            .competencesDeclarees("Cultiver demain : de la graine à la récolte")
                            .objectifSeance("Découvrir les techniques agronomiques durables et l'entrepreneuriat agricole.")
                            .niveauCible("Tous niveaux")
                            .effectifMax(25)
                            .fichePubliee(true)
                            .statutValidation(StatutValidationIntervenant.VALIDE)
                            .build(),
                    Intervenant.builder()
                            .prenom("Cheikh")
                            .nom("Gaye")
                            .email("cheikh.gaye@barreau.sn")
                            .metier("Avocat")
                            .entreprise("Barreau de Dakar")
                            .secteur("Droit")
                            .ville("Dakar")
                            .avatarUrl("/images/editorial/atelier-droit.jpg")
                            .competencesDeclarees("Plaider, négocier : le métier d'avocat")
                            .objectifSeance("Comprendre le rôle de l'avocat et s'initier à l'argumentation juridique.")
                            .niveauCible("Terminale")
                            .effectifMax(25)
                            .fichePubliee(true)
                            .statutValidation(StatutValidationIntervenant.VALIDE)
                            .build()
            ));
        }

        syncExistingUsersToDomainEntities();

        // Assure photo de profil et histoire de transmission par défaut aux intervenants déjà en base
        List<String> defaultAvatars = List.of(
                "/images/editorial/atelier-telecom.jpg",
                "/images/editorial/atelier-finance.jpg",
                "/images/editorial/atelier-medecine.jpg",
                "/images/editorial/atelier-agronomie.jpg",
                "/images/editorial/atelier-droit.jpg"
        );
        List<Intervenant> allIntervenants = intervenantRepository.findAll();
        boolean updatedIntervenants = false;
        for (int idx = 0; idx < allIntervenants.size(); idx++) {
            Intervenant inter = allIntervenants.get(idx);
            if (inter.getAvatarUrl() == null || inter.getAvatarUrl().isBlank()) {
                inter.setAvatarUrl(defaultAvatars.get(idx % defaultAvatars.size()));
                updatedIntervenants = true;
            }
            if (inter.getPourquoiJeTransmets() == null || inter.getPourquoiJeTransmets().isBlank()) {
                String nomLower = (inter.getNom() != null ? inter.getNom() : "").toLowerCase();
                if (nomLower.contains("ndiaye")) {
                    inter.setPersonneInspirante("M. Mamadou Diop · Professeur de maths à Kaolack");
                    inter.setPourquoiJeTransmets("En 3e à Kaolack, un professeur de maths m'a parlé d'ingénierie télécom. Aujourd'hui je rends ce qu'on m'a donné.");
                } else if (nomLower.contains("sow")) {
                    inter.setPersonneInspirante("Ma tante Astou · Commerçante à Saint-Louis");
                    inter.setPourquoiJeTransmets("À Saint-Louis, ma tante tenait ses carnets de comptes chaque soir avec moi. C'est elle qui m'a donné le goût d'une finance utile.");
                } else if (nomLower.contains("faye")) {
                    inter.setPersonneInspirante("M. Saliou Ndiaye · Infirmier-chef à Thiès");
                    inter.setPourquoiJeTransmets("Au dispensaire de Thiès, un infirmier-chef m'a laissé observer ses gardes en Première. Une phrase de lui a suffi pour que j'ose médecine.");
                } else if (nomLower.contains("diop")) {
                    inter.setPersonneInspirante("Mme Khady Ba · Conseillère agricole à Tambacounda");
                    inter.setPourquoiJeTransmets("Enfant à Tambacounda, une ingénieure venue conseiller le champ familial m'a prouvé que la science pouvait nourrir nos terroirs.");
                } else if (nomLower.contains("gaye")) {
                    inter.setPersonneInspirante("Mme Ndèye Seck · Professeure de français à Ziguinchor");
                    inter.setPourquoiJeTransmets("En Seconde à Ziguinchor, ma professeure de français m'a inscrit au club d'éloquence alors que je n'osais jamais lever la main.");
                } else {
                    inter.setPourquoiJeTransmets("Au lycée, un aîné a pris le temps d'éclairer ma voie. Aujourd'hui je rends ce qu'on m'a transmis.");
                }
                updatedIntervenants = true;
            }
        }
        if (updatedIntervenants) {
            intervenantRepository.saveAll(allIntervenants);
        }

        if (disponibiliteRepository.count() == 0) {
            disponibiliteRepository.saveAll(List.of(
                    Disponibilite.builder()
                            .date(LocalDate.of(2026, 11, 5))
                            .heureDebut(LocalTime.of(10, 0))
                            .heureFin(LocalTime.of(11, 30))
                            .dureeMinutes(90)
                            .format("En ligne")
                            .intervenantNom("M. Baila Ndiaye")
                            .ecoleNom("Lycée Blaise Diagne, Dakar")
                            .nombreEleves(32)
                            .estPassee(true)
                            .noteEvaluation(4.6)
                            .statut(StatutDisponibilite.RESERVEE)
                            .build(),
                    Disponibilite.builder()
                            .date(LocalDate.of(2026, 11, 12))
                            .heureDebut(LocalTime.of(10, 0))
                            .heureFin(LocalTime.of(11, 30))
                            .dureeMinutes(90)
                            .format("Présentiel")
                            .intervenantNom("M. Baila Ndiaye")
                            .ecoleNom("Lycée Seydina Limamou Laye, Guédiawaye")
                            .nombreEleves(28)
                            .estPassee(true)
                            .noteEvaluation(4.8)
                            .statut(StatutDisponibilite.RESERVEE)
                            .build(),
                    Disponibilite.builder()
                            .date(LocalDate.of(2026, 11, 13))
                            .heureDebut(LocalTime.of(8, 30))
                            .heureFin(LocalTime.of(10, 0))
                            .dureeMinutes(90)
                            .format("Présentiel")
                            .intervenantNom("M. Baila Ndiaye")
                            .ecoleNom("Lycée John F. Kennedy, Dakar")
                            .nombreEleves(30)
                            .estPassee(true)
                            .noteEvaluation(null)
                            .statut(StatutDisponibilite.RESERVEE)
                            .build(),
                    Disponibilite.builder()
                            .date(LocalDate.of(2026, 11, 26))
                            .heureDebut(LocalTime.of(10, 0))
                            .heureFin(LocalTime.of(11, 30))
                            .dureeMinutes(90)
                            .format("Présentiel")
                            .intervenantNom("M. Baila Ndiaye")
                            .ecoleNom("Lycée Seydina Limamou Laye, Guédiawaye")
                            .nombreEleves(12)
                            .estPassee(false)
                            .statut(StatutDisponibilite.RESERVEE)
                            .build(),
                    Disponibilite.builder()
                            .date(LocalDate.of(2026, 12, 3))
                            .heureDebut(LocalTime.of(10, 0))
                            .heureFin(LocalTime.of(11, 30))
                            .dureeMinutes(90)
                            .format("En ligne")
                            .intervenantNom("M. Baila Ndiaye")
                            .estPassee(false)
                            .statut(StatutDisponibilite.LIBRE)
                            .build(),
                    Disponibilite.builder()
                            .date(LocalDate.of(2026, 12, 10))
                            .heureDebut(LocalTime.of(10, 0))
                            .heureFin(LocalTime.of(11, 30))
                            .dureeMinutes(90)
                            .format("Présentiel")
                            .intervenantNom("M. Baila Ndiaye")
                            .estPassee(false)
                            .statut(StatutDisponibilite.LIBRE)
                            .build(),
                    Disponibilite.builder()
                            .date(LocalDate.of(2026, 11, 24))
                            .heureDebut(LocalTime.of(14, 30))
                            .heureFin(LocalTime.of(16, 0))
                            .dureeMinutes(90)
                            .format("Présentiel")
                            .intervenantNom("Mme Mariama Sow")
                            .estPassee(false)
                            .statut(StatutDisponibilite.LIBRE)
                            .build(),
                    Disponibilite.builder()
                            .date(LocalDate.of(2026, 12, 8))
                            .heureDebut(LocalTime.of(14, 0))
                            .heureFin(LocalTime.of(15, 30))
                            .dureeMinutes(90)
                            .format("En ligne")
                            .intervenantNom("Dr Ibrahima Faye")
                            .estPassee(false)
                            .statut(StatutDisponibilite.LIBRE)
                            .build(),
                    Disponibilite.builder()
                            .date(LocalDate.of(2026, 11, 19))
                            .heureDebut(LocalTime.of(9, 0))
                            .heureFin(LocalTime.of(10, 30))
                            .dureeMinutes(90)
                            .format("Présentiel")
                            .intervenantNom("Mme Awa Diop")
                            .estPassee(false)
                            .statut(StatutDisponibilite.LIBRE)
                            .build(),
                    Disponibilite.builder()
                            .date(LocalDate.of(2026, 11, 27))
                            .heureDebut(LocalTime.of(15, 0))
                            .heureFin(LocalTime.of(16, 30))
                            .dureeMinutes(90)
                            .format("Présentiel")
                            .intervenantNom("Me Cheikh Gaye")
                            .estPassee(false)
                            .statut(StatutDisponibilite.LIBRE)
                            .build()
            ));
        }

        if (demandeRepository.count() == 0) {
            demandeRepository.save(Demande.builder()
                    .competenceLibelle("Réseaux mobiles et cybersécurité au quotidien")
                    .classeOuGroupe("Terminale S2 · Lycée Seydina Limamou Laye")
                    .nombreEleves(12)
                    .dateSouhaitee(LocalDate.of(2026, 12, 3))
                    .message("Créneau du jeudi 3 décembre, 10h00 – 11h30, en ligne, pour 12 élèves de Terminale S2.")
                    .statut(StatutDemande.EN_ATTENTE)
                    .build());
        }

        if (rencontreRepository.count() == 0) {
            rencontreRepository.saveAll(List.of(
                    Rencontre.builder()
                            .titre("Gérer un budget, épargner, comprendre un crédit")
                            .date(LocalDate.of(2026, 11, 18))
                            .dateLabel("Mercredi 18 novembre")
                            .heureDebut(LocalTime.of(14, 30))
                            .plageHoraire("14h30 – 16h00")
                            .dureeMinutes(90)
                            .nombrePlaces(15)
                            .intervenantNom("Mme Mariama Sow")
                            .organisation("Banque Atlantique")
                            .ecoleNom("Lycée Seydina Limamou Laye")
                            .secteur("Finance")
                            .format("Présentiel")
                            .lieu("Salle 12, Lycée Seydina Limamou Laye")
                            .lieuCourt("en salle 12")
                            .groupe("Tle S1 · Finance")
                            .convocationEnvoyee(true)
                            .rappelTexte("Rappel automatique prévu le lundi 16 novembre.")
                            .question1("Quel métier de la banque vous intrigue le plus ?")
                            .question2("Quelle question aimeriez-vous poser sur l'argent au quotidien ?")
                            .statutValidation(StatutRencontre.VALIDEE)
                            .build(),
                    Rencontre.builder()
                            .titre("Comprendre comment fonctionne un réseau mobile")
                            .date(LocalDate.of(2026, 11, 26))
                            .dateLabel("Jeudi 26 novembre")
                            .heureDebut(LocalTime.of(10, 0))
                            .plageHoraire("10h00 – 11h30")
                            .dureeMinutes(90)
                            .nombrePlaces(12)
                            .intervenantNom("M. Baila Ndiaye")
                            .organisation("Orange")
                            .ecoleNom("Lycée Seydina Limamou Laye")
                            .secteur("Numérique")
                            .format("Présentiel")
                            .lieu("Salle polyvalente, Lycée Seydina Limamou Laye")
                            .lieuCourt("en salle polyvalente")
                            .groupe("Tle S2 · Numérique")
                            .convocationEnvoyee(false)
                            .rappelTexte("Rappel automatique prévu le mardi 24 novembre.")
                            .question1("Que se passe-t-il quand j'envoie un message depuis mon téléphone ?")
                            .question2("Quelles études mènent aux métiers du réseau ?")
                            .statutValidation(StatutRencontre.VALIDEE)
                            .build(),
                    Rencontre.builder()
                            .titre("Les gestes qui sauvent et le métier de soignant")
                            .date(LocalDate.of(2026, 12, 8))
                            .dateLabel("Mardi 8 décembre")
                            .heureDebut(LocalTime.of(14, 0))
                            .plageHoraire("14h00 – 15h30")
                            .dureeMinutes(90)
                            .nombrePlaces(8)
                            .intervenantNom("Dr Ibrahima Faye")
                            .organisation("Hôpital Principal de Dakar")
                            .ecoleNom("Lycée Seydina Limamou Laye")
                            .secteur("Santé")
                            .format("En ligne")
                            .lieu("En ligne · lien envoyé après validation")
                            .lieuCourt("en ligne")
                            .groupe("1re S1 · Santé")
                            .convocationEnvoyee(false)
                            .rappelTexte("Disponible une fois la séance confirmée par l'intervenant.")
                            .question1("Quel geste simple peut sauver une vie ?")
                            .question2("Comment se prépare-t-on à devenir médecin ?")
                            .statutValidation(StatutRencontre.EN_ATTENTE)
                            .build(),
                    Rencontre.builder()
                            .titre("Simuler un procès : le métier d'avocat")
                            .date(LocalDate.of(2026, 12, 15))
                            .dateLabel("Mardi 15 décembre")
                            .heureDebut(LocalTime.of(10, 0))
                            .plageHoraire("10h00 – 11h30")
                            .dureeMinutes(90)
                            .nombrePlaces(14)
                            .intervenantNom("Me Cheikh Gaye")
                            .organisation("Barreau de Dakar")
                            .ecoleNom("Lycée Seydina Limamou Laye")
                            .secteur("Droit")
                            .format("Présentiel")
                            .lieu("Salle 8, Lycée Seydina Limamou Laye")
                            .lieuCourt("en salle 8")
                            .groupe("Tle L1 · Droit")
                            .convocationEnvoyee(false)
                            .rappelTexte("Rappel automatique prévu le dimanche 13 décembre.")
                            .question1("Quelle affaire célèbre vous a donné envie de plaider ?")
                            .question2("Comment devient-on avocat au Sénégal ?")
                            .statutValidation(StatutRencontre.VALIDEE)
                            .build()
            ));
        }

        if (eleveRepository.count() == 0) {
            eleveRepository.saveAll(List.of(
                    Eleve.builder()
                            .prenom("Fatou").nom("Seck").classe("Terminale").filiere("Numérique")
                            .telephone("Parent · 77 412 38 05").emailParent("famille.seck@gmail.com").emailEleve("fatou.seck@eleve.sn")
                            .consentementOk(true).statutSeance("plan").presenceLabel("Présent (2/2)")
                            .prochaineSeanceDate("Jeu. 26 nov. · 10h00")
                            .prochaineSeanceMetier("Numérique · M. Baila Ndiaye (Orange)")
                            .prochaineSeanceFormat("Présentiel")
                            .bilanNote(5)
                            .bilanSeance("Jeu. 22 oct. · Numérique, M. Baila Ndiaye (Orange)")
                            .bilanMentor("Très curieuse, elle a posé les meilleures questions du groupe.")
                            .bilanEleve("J'ai compris comment un appel passe d'un téléphone à l'autre.")
                            .bilanPiste("Fort intérêt confirmé pour le développement logiciel")
                            .bilanCourt("Fort intérêt pour le développement logiciel")
                            .build(),
                    Eleve.builder()
                            .prenom("Moussa").nom("Diallo").classe("Terminale").filiere("Numérique")
                            .telephone("Élève · 78 301 22 64").emailParent("famille.diallo@gmail.com").emailEleve("moussa.diallo@eleve.sn")
                            .consentementOk(true).statutSeance("plan").presenceLabel("Présent (1/1)")
                            .prochaineSeanceDate("Jeu. 26 nov. · 10h00")
                            .prochaineSeanceMetier("Numérique · M. Baila Ndiaye (Orange)")
                            .prochaineSeanceFormat("Présentiel")
                            .bilanNote(5)
                            .bilanSeance("Jeu. 22 oct. · Numérique, M. Baila Ndiaye (Orange)")
                            .bilanMentor("Attentif, il a demandé quelles études mènent à l'ingénierie réseau.")
                            .bilanEleve("Les antennes, c'est beaucoup plus complexe que je pensais.")
                            .bilanPiste("Piste ingénierie réseaux et télécoms")
                            .bilanCourt("Curieux des réseaux et de la 5G")
                            .build(),
                    Eleve.builder()
                            .prenom("Aminata").nom("Ba").classe("Terminale").filiere("Droit")
                            .telephone("Parent · 77 560 91 18").emailParent("famille.ba@gmail.com").emailEleve("aminata.ba@eleve.sn")
                            .consentementOk(true).statutSeance("plan").presenceLabel("Présent (2/2)")
                            .prochaineSeanceDate("Ven. 27 nov. · 15h00")
                            .prochaineSeanceMetier("Droit · Me Cheikh Gaye (Barreau de Dakar)")
                            .prochaineSeanceFormat("Présentiel")
                            .bilanNote(4)
                            .bilanSeance("Jeu. 5 nov. · Droit, Me Cheikh Gaye (Barreau de Dakar)")
                            .bilanMentor("Bonne prise de parole pendant la simulation de procès.")
                            .bilanEleve("J'ai vu qu'on peut défendre quelqu'un sans crier.")
                            .bilanPiste("Piste droit des affaires")
                            .bilanCourt("À l'aise à l'oral, piste droit des affaires")
                            .build(),
                    Eleve.builder()
                            .prenom("Ibrahima").nom("Ndoye").classe("Première").filiere("Santé")
                            .telephone("Parent · 76 244 07 53").emailParent("famille.ndoye@gmail.com").emailEleve("ibrahima.ndoye@eleve.sn")
                            .consentementOk(false).statutSeance("annule").presenceLabel("Annulée")
                            .motifStatut("consentement parental non reçu")
                            .build(),
                    Eleve.builder()
                            .prenom("Khady").nom("Sarr").classe("Première").filiere("Santé")
                            .telephone("Parent · 77 118 49 20").emailParent("famille.sarr@gmail.com").emailEleve("khady.sarr@eleve.sn")
                            .consentementOk(true).statutSeance("plan").presenceLabel("Présent (1/1)")
                            .prochaineSeanceDate("Mar. 8 déc. · 14h00")
                            .prochaineSeanceMetier("Santé · Dr Ibrahima Faye (Hôpital Principal)")
                            .prochaineSeanceFormat("En ligne")
                            .bilanNote(5)
                            .bilanSeance("Mar. 3 nov. · Santé, Dr Ibrahima Faye (Hôpital Principal)")
                            .bilanMentor("Volontaire pour la démonstration, gestes très sûrs.")
                            .bilanEleve("J'ai appris à faire un massage cardiaque.")
                            .bilanPiste("Piste études d'infirmière puis médecine")
                            .bilanCourt("Veut devenir infirmière")
                            .build(),
                    Eleve.builder()
                            .prenom("Cheikh").nom("Fall").classe("Seconde").filiere("Finance")
                            .telephone("Élève · 78 665 30 41").emailParent("famille.fall@gmail.com").emailEleve("cheikh.fall@eleve.sn")
                            .consentementOk(true).statutSeance("plan").presenceLabel("Présent (1/2)")
                            .prochaineSeanceDate("Mer. 18 nov. · 14h30")
                            .prochaineSeanceMetier("Finance · Mme Mariama Sow (Banque Atlantique)")
                            .prochaineSeanceFormat("Présentiel")
                            .bilanNote(4)
                            .bilanSeance("Mar. 10 nov. · Finance, Mme Mariama Sow (Banque Atlantique)")
                            .bilanMentor("À l'aise avec les chiffres, bonne question sur l'épargne.")
                            .bilanEleve("Je sais maintenant comment fonctionne un crédit.")
                            .bilanPiste("Piste gestion et finance, à approfondir")
                            .bilanCourt("Bon sens du chiffre, piste finance")
                            .build(),
                    Eleve.builder()
                            .prenom("Mariama").nom("Thiam").classe("Terminale").filiere("Droit")
                            .telephone("Parent · 70 912 55 06").emailParent("famille.thiam@gmail.com").emailEleve("mariama.thiam@eleve.sn")
                            .consentementOk(true).statutSeance("report").presenceLabel("Reportée")
                            .motifStatut("devoir surveillé le même jour")
                            .prochaineSeanceDate("Mar. 24 nov. · 14h30")
                            .prochaineSeanceMetier("Finance · Mme Mariama Sow (Banque Atlantique)")
                            .prochaineSeanceFormat("Présentiel")
                            .build(),
                    Eleve.builder()
                            .prenom("Ousmane").nom("Gueye").classe("3e").filiere("Agriculture")
                            .telephone("Parent · 77 803 16 72").emailParent("famille.gueye@gmail.com").emailEleve("ousmane.gueye@eleve.sn")
                            .consentementOk(true).statutSeance("plan").presenceLabel("Aucune séance encore")
                            .prochaineSeanceDate("Jeu. 19 nov. · 09h00")
                            .prochaineSeanceMetier("Agriculture · Mme Awa Diop (Sodefitex)")
                            .prochaineSeanceFormat("Présentiel")
                            .build(),
                    Eleve.builder()
                            .prenom("Astou").nom("Mbaye").classe("Seconde").filiere("Numérique")
                            .telephone("Élève · 76 530 84 19").emailParent("famille.mbaye@gmail.com").emailEleve("astou.mbaye@eleve.sn")
                            .consentementOk(true).statutSeance("none").presenceLabel("Présent (1/2)")
                            .bilanNote(3)
                            .bilanSeance("Jeu. 22 oct. · Numérique, M. Baila Ndiaye (Orange)")
                            .bilanMentor("Présente mais discrète, à encourager pour la prochaine séance.")
                            .bilanEleve("C'était intéressant mais je ne sais pas si c'est pour moi.")
                            .bilanPiste("Piste encore ouverte, à retravailler avec la conseillère")
                            .bilanCourt("Intérêt mitigé, à accompagner")
                            .build(),
                    Eleve.builder()
                            .prenom("Pape Samba").nom("Diop").classe("3e").filiere("Finance")
                            .telephone("Parent · 78 227 63 90").emailParent("famille.diop@gmail.com").emailEleve("papesamba.diop@eleve.sn")
                            .consentementOk(true).statutSeance("annule").presenceLabel("Annulée")
                            .motifStatut("sortie scolaire ce jour-là")
                            .build()
            ));
        }

        if (evaluationRepository.count() == 0) {
            evaluationRepository.saveAll(List.of(
                    Evaluation.builder()
                            .ecoleNom("Lycée Seydina Limamou Laye")
                            .intervenantNom("M. Baila Ndiaye")
                            .seanceTitre("Réseaux mobiles et cybersécurité au quotidien")
                            .auteurRole("ECOLE")
                            .note(5)
                            .clarte(5)
                            .competencesTransmises("Fonctionnement d'une antenne-relais;Détection des arnaques Mobile Money;Filières ingénieur télécoms")
                            .retourEleve("J'ai compris comment un appel passe d'un téléphone à l'autre et quelles études choisir après mon bac S2.")
                            .pisteOrientation("Ingénierie réseaux & télécoms")
                            .contenu("Atelier très vivant avec démonstration concrète, 28 élèves captivés.")
                            .dateEvaluation(LocalDateTime.of(2026, 11, 12, 12, 0))
                            .build(),
                    Evaluation.builder()
                            .ecoleNom("Lycée Blaise Diagne")
                            .intervenantNom("Dr Ibrahima Faye")
                            .seanceTitre("Les gestes qui sauvent et le métier de soignant")
                            .auteurRole("ECOLE")
                            .note(5)
                            .clarte(5)
                            .competencesTransmises("Massage cardiaque & PLS;Chaîne des secours à Dakar;Parcours médecine et sciences infirmières")
                            .retourEleve("Pratiquer les gestes d'urgence avec un vrai médecin urgentiste m'a donné le déclic pour les études de santé.")
                            .pisteOrientation("Médecine & soins infirmiers")
                            .contenu("30 élèves formés aux premiers gestes qui sauvent.")
                            .dateEvaluation(LocalDateTime.of(2026, 11, 9, 16, 0))
                            .build(),
                    Evaluation.builder()
                            .ecoleNom("Lycée John F. Kennedy")
                            .intervenantNom("Me Cheikh Gaye")
                            .seanceTitre("Plaider, négocier : le métier d'avocat")
                            .auteurRole("ECOLE")
                            .note(5)
                            .clarte(5)
                            .competencesTransmises("Structurer une plaidoirie;Écoute contradictoire;Études de droit au Sénégal")
                            .retourEleve("J'ai découvert qu'argumenter avec calme est plus fort que parler fort.")
                            .pisteOrientation("Droit des affaires & magistrature")
                            .contenu("Simulation d'audience remarquable avec les élèves de Terminale L.")
                            .dateEvaluation(LocalDateTime.of(2026, 11, 14, 11, 30))
                            .build(),
                    Evaluation.builder()
                            .ecoleNom("Université Cheikh Anta Diop · ESP Dakar")
                            .intervenantNom("Mme Awa Diop")
                            .seanceTitre("Cultiver demain : agrotech et souveraineté alimentaire")
                            .auteurRole("ECOLE")
                            .note(5)
                            .clarte(5)
                            .competencesTransmises("Irrigation intelligente au Sahel;Transformation locale;Entrepreneuriat agricole")
                            .retourEleve("L'agronomie mêle sciences, capteurs et impact direct sur nos terroirs.")
                            .pisteOrientation("Génie agronomique & agro-industrie")
                            .contenu("Échange très riche avec les étudiants ingénieurs sur les débouchés agricoles.")
                            .dateEvaluation(LocalDateTime.of(2026, 11, 16, 15, 30))
                            .build()
            ));
        }

        if (carteJerejefRepository.count() == 0) {
            carteJerejefRepository.saveAll(List.of(
                    CarteJerejef.builder()
                            .ecoleNom("Lycée Seydina Limamou Laye")
                            .ville("Guédiawaye")
                            .classeLabel("Terminale S2")
                            .enseignantNom("Mme Hélène Lemare · Référente orientation")
                            .intervenantNom("M. Baila Ndiaye")
                            .intervenantEntreprise("Orange")
                            .secteur("Numérique")
                            .seanceTitre("Réseaux mobiles et cybersécurité au quotidien")
                            .elevesTouches(19)
                            .messageGratitude("La Terminale S2 du Lycée Seydina Limamou Laye vous dit Jërëjëf M. Ndiaye ! Grâce à vous, 19 élèves ont découvert un métier qu'ils n'osaient pas imaginer.")
                            .motDesEleves("Revenez quand vous voulez au lycée, la maquette d'antenne-relais nous a tous marqués ! — Fatou & Moussa, délégués")
                            .motifPalette("terracotta")
                            .dateEnvoi(LocalDateTime.of(2026, 11, 13, 14, 20))
                            .build(),
                    CarteJerejef.builder()
                            .ecoleNom("Lycée Blaise Diagne")
                            .ville("Dakar")
                            .classeLabel("Première S1")
                            .enseignantNom("M. Ousmane Diouf · Professeur principal")
                            .intervenantNom("M. Baila Ndiaye")
                            .intervenantEntreprise("Orange")
                            .secteur("Numérique")
                            .seanceTitre("Architecture d'un réseau mobile & prévention des arnaques")
                            .elevesTouches(24)
                            .messageGratitude("La Première S1 du Lycée Blaise Diagne vous dit Jërëjëf M. Ndiaye ! Grâce à votre patience et vos exemples concrets, 24 élèves voient désormais les sciences autrement.")
                            .motDesEleves("Merci d'avoir répondu à toutes nos questions sur les études d'ingénieur à Dakar !")
                            .motifPalette("oasis")
                            .dateEnvoi(LocalDateTime.of(2026, 11, 7, 16, 45))
                            .build(),
                    CarteJerejef.builder()
                            .ecoleNom("Lycée John F. Kennedy")
                            .ville("Dakar")
                            .classeLabel("Terminale L1")
                            .enseignantNom("Mme Aïssatou Fall · Censeure")
                            .intervenantNom("Me Cheikh Gaye")
                            .intervenantEntreprise("Barreau de Dakar")
                            .secteur("Droit")
                            .seanceTitre("Plaider, négocier : le métier d'avocat")
                            .elevesTouches(18)
                            .messageGratitude("La Terminale L1 du Lycée John F. Kennedy vous dit Jërëjëf Me Gaye ! Grâce à vous, 18 élèves ont osé prendre la parole et défendre un dossier avec assurance.")
                            .motDesEleves("Votre conseil « convaincre sans élever la voix » est affiché dans notre salle de classe.")
                            .motifPalette("palme")
                            .dateEnvoi(LocalDateTime.of(2026, 11, 15, 10, 30))
                            .build()
            ));
        }

        if (notificationRepository.count() == 0) {
            LocalDateTime now = LocalDateTime.now();
            notificationRepository.saveAll(List.of(
                    Notification.builder()
                            .roleCible("FONDATION")
                            .titre("Nouvelle demande de séance à valider")
                            .message("Lycée Seydina Limamou Laye demande « Réseaux mobiles » pour 12 élèves de Terminale S2.")
                            .categorie("DEMANDE")
                            .lien("/app/demandes")
                            .lu(false)
                            .dateCreation(now.minusMinutes(25))
                            .build(),
                    Notification.builder()
                            .roleCible("FONDATION")
                            .titre("Séance en attente de validation")
                            .message("Dr Ibrahima Faye (Santé) — séance du 8 décembre en attente de validation Fondation M.")
                            .categorie("SEANCE")
                            .lien("/app/seances")
                            .lu(false)
                            .dateCreation(now.minusHours(2))
                            .build(),
                    Notification.builder()
                            .roleCible("FONDATION")
                            .titre("Accord parental manquant")
                            .message("1 élève inscrit (Ibrahima Ndoye · Première) n'a pas encore son accord parental validé.")
                            .categorie("ACCORD")
                            .lien("/app/eleves")
                            .lu(false)
                            .dateCreation(now.minusHours(5))
                            .build(),
                    Notification.builder()
                            .roleCible("ECOLE")
                            .titre("Convocation prête à envoyer")
                            .message("La séance du 26 nov. avec M. Baila Ndiaye est confirmée : envoyez la convocation aux 12 élèves.")
                            .categorie("SEANCE")
                            .lien("/app/seances")
                            .lu(false)
                            .dateCreation(now.minusMinutes(40))
                            .build(),
                    Notification.builder()
                            .roleCible("ECOLE")
                            .titre("Accord parental en attente")
                            .message("Relancez la famille d'Ibrahima Ndoye avant de l'inscrire à une nouvelle séance.")
                            .categorie("ACCORD")
                            .lien("/app/eleves")
                            .lu(false)
                            .dateCreation(now.minusHours(3))
                            .build(),
                    Notification.builder()
                            .roleCible("INTERVENANT")
                            .titre("Nouvelle demande d'établissement")
                            .message("Le Lycée Seydina Limamou Laye souhaite réserver votre créneau du jeudi 3 décembre.")
                            .categorie("DEMANDE")
                            .lien("/app")
                            .lu(false)
                            .dateCreation(now.minusMinutes(15))
                            .build(),
                    Notification.builder()
                            .roleCible("INTERVENANT")
                            .titre("Séance terminée à évaluer")
                            .message("Merci de noter votre intervention au Lycée John F. Kennedy pour le suivi d'impact.")
                            .categorie("EVALUATION")
                            .lien("/app/creneaux")
                            .lu(false)
                            .dateCreation(now.minusHours(4))
                            .build(),
                    Notification.builder()
                            .roleCible("MECENE")
                            .titre("Rapport d'impact mis à jour")
                            .message("De nouvelles séances validées et bilans d'orientation élèves sont consultables en temps réel.")
                            .categorie("IMPACT")
                            .lien("/app")
                            .lu(false)
                            .dateCreation(now.minusHours(1))
                            .build()
            ));
        }
    }

    private void ensureAvatarColumnsAreText() {
        List<String> ddlFixes = List.of(
                "ALTER TABLE ecoles ADD COLUMN IF NOT EXISTS invitation_token VARCHAR(255)",
                "ALTER TABLE intervenants ADD COLUMN IF NOT EXISTS pourquoi_je_transmets TEXT",
                "ALTER TABLE intervenants ADD COLUMN IF NOT EXISTS personne_inspirante VARCHAR(255)",
                "ALTER TABLE ecoles ADD COLUMN IF NOT EXISTS invitation_expires_at TIMESTAMP",
                "ALTER TABLE ecoles ADD COLUMN IF NOT EXISTS compte_active BOOLEAN NOT NULL DEFAULT FALSE",
                "ALTER TABLE eleves ADD COLUMN IF NOT EXISTS est_mineur BOOLEAN NOT NULL DEFAULT TRUE",
                "ALTER TABLE eleves ADD COLUMN IF NOT EXISTS email_eleve VARCHAR(255)",
                "ALTER TABLE accords_parentaux ADD COLUMN IF NOT EXISTS eleve_id BIGINT",
                "ALTER TABLE accords_parentaux ADD COLUMN IF NOT EXISTS eleve_nom VARCHAR(255)",
                "ALTER TABLE accords_parentaux ADD COLUMN IF NOT EXISTS eleve_classe VARCHAR(255)",
                "ALTER TABLE accords_parentaux ADD COLUMN IF NOT EXISTS ecole_nom VARCHAR(255)",
                "ALTER TABLE accords_parentaux ADD COLUMN IF NOT EXISTS sign_token VARCHAR(255)",
                "ALTER TABLE accords_parentaux ADD COLUMN IF NOT EXISTS commentaire TEXT",
                "ALTER TABLE accords_parentaux DROP CONSTRAINT IF EXISTS accords_parentaux_statut_check",
                "ALTER TABLE accords_parentaux DROP CONSTRAINT IF EXISTS accords_parentaux_forme_check",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS eleve_id BIGINT",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS eleve_nom VARCHAR(255)",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS rencontre_id BIGINT",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS disponibilite_id BIGINT",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS seance_titre VARCHAR(255)",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS ecole_nom VARCHAR(255)",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS intervenant_nom VARCHAR(255)",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS auteur_role VARCHAR(255)",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS competences_non_atteintes TEXT",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS retour_eleve TEXT",
                "ALTER TABLE evaluations ADD COLUMN IF NOT EXISTS piste_orientation VARCHAR(255)",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS titre_masterclass VARCHAR(255)",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS secteur VARCHAR(255)",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS competences_visees TEXT",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS objectif_masterclass TEXT",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS etape1_accroche TEXT",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS etape2_atelier TEXT",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS etape3_echange TEXT",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS niveau_cible VARCHAR(255)",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS effectif_max INTEGER",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS prerequis_logistiques TEXT",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS lien_visio_ou_lieu VARCHAR(255)",
                "ALTER TABLE disponibilites ADD COLUMN IF NOT EXISTS est_preparee BOOLEAN NOT NULL DEFAULT FALSE",
                "ALTER TABLE users ALTER COLUMN avatar_url TYPE TEXT",
                "ALTER TABLE intervenants ALTER COLUMN avatar_url TYPE TEXT",
                "ALTER TABLE ecoles ALTER COLUMN avatar_url TYPE TEXT",
                "ALTER TABLE accords_parentaux ALTER COLUMN document_url TYPE TEXT",
                "ALTER TABLE evaluations ALTER COLUMN competences_transmises TYPE TEXT"
        );
        for (String sql : ddlFixes) {
            try {
                jdbcTemplate.execute(sql);
            } catch (Exception ignored) {
                // Déjà à jour ou table non encore créée
            }
        }
    }

    private void seedUserIfAbsent(String username, String email, String firstName, String lastName, String phone, Role role) {
        if (!userRepository.existsByEmail(email) && !userRepository.existsByUsername(username)) {
            userRepository.save(User.builder()
                    .username(username)
                    .email(email)
                    .firstName(firstName)
                    .lastName(lastName)
                    .phone(phone)
                    .password(passwordEncoder.encode("motdepasse"))
                    .role(role)
                    .statutValidation(StatutValidation.VALIDE)
                    .enabled(true)
                    .build());
        }
    }

    private void syncExistingUsersToDomainEntities() {
        List<Intervenant> allIntervenants = intervenantRepository.findAll();
        List<Ecole> allEcoles = ecoleRepository.findAll();
        for (User u : userRepository.findAll()) {
            if (u.getEmail() == null || u.getEmail().isBlank()) continue;
            String email = u.getEmail().trim().toLowerCase();
            if (u.getRole() == Role.INTERVENANT) {
                boolean found = allIntervenants.stream()
                        .anyMatch(i -> i.getEmail() != null && i.getEmail().equalsIgnoreCase(email));
                if (!found) {
                    intervenantRepository.save(Intervenant.builder()
                            .prenom(u.getFirstName() != null ? u.getFirstName().trim() : "")
                            .nom(u.getLastName() != null ? u.getLastName().trim() : "")
                            .email(email)
                            .metier("Intervenant professionnel")
                            .secteur("Numérique")
                            .ville("Dakar")
                            .avatarUrl(u.getAvatarUrl() != null && !u.getAvatarUrl().isBlank()
                                    ? u.getAvatarUrl()
                                    : "/images/editorial/atelier-telecom.jpg")
                            .niveauCible("Première")
                            .effectifMax(30)
                            .fichePubliee(true)
                            .statutValidation(u.getStatutValidation() == StatutValidation.VALIDE
                                    ? StatutValidationIntervenant.VALIDE
                                    : StatutValidationIntervenant.EN_ATTENTE)
                            .build());
                }
            } else if (u.getRole() == Role.ECOLE) {
                boolean found = allEcoles.stream()
                        .anyMatch(e -> e.getEmailContact() != null && e.getEmailContact().equalsIgnoreCase(email));
                if (!found) {
                    String full = ((u.getFirstName() != null ? u.getFirstName() : "") + " "
                            + (u.getLastName() != null ? u.getLastName() : "")).trim();
                    ecoleRepository.save(Ecole.builder()
                            .nom(u.getLastName() != null && !u.getLastName().isBlank()
                                    ? u.getLastName().trim()
                                    : "Établissement partenaire")
                            .ville("Dakar")
                            .nomReferent(full)
                            .emailContact(email)
                            .telephone(u.getPhone())
                            .notifRappelJ2(true)
                            .notifReponseIntervenant(true)
                            .notifResumeHebdo(false)
                            .compteActive(true)
                            .statutValidation(u.getStatutValidation() == StatutValidation.VALIDE
                                    ? StatutValidationEcole.VALIDE
                                    : StatutValidationEcole.EN_ATTENTE)
                            .build());
                }
            }
        }
    }
}
