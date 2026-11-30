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
import com.maister.tisseursdedestin.features.fil.data.entity.Publication;
import com.maister.tisseursdedestin.features.fil.repository.PublicationRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Component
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
    private final PublicationRepository publicationRepository;
    private final PasswordEncoder passwordEncoder;
    private final JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) {
        ensureAvatarColumnsAreText();
        seedUserIfAbsent("baila.wane", "baila.wane@gmail.com", "Baila", "Wane", "771002030", Role.INTERVENANT);
        seedUserIfAbsent("sandrine.lemare", "sandrine.lemare@lyceeslimamou.edu.sn", "Sandrine", "Lemare", "770001234", Role.ECOLE);
        seedUserIfAbsent("samirath.lawani", "samirath@tisseurdudestin.sn", "Samirath", "Lawani", "779008070", Role.FONDATION);
        seedUserIfAbsent("amadou.diaw", "diaw@mecene.sn", "Amadou", "Diaw", "778009010", Role.MECENE);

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
                            .avatarUrl("/images/editorial/mentor-mariama-finance.jpg")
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
                            .avatarUrl("/images/editorial/mentor-ibrahima-medecin.jpg")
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
                            .avatarUrl("/images/editorial/mentor-cheikh-avocat.jpg")
                            .competencesDeclarees("Plaider, négocier : le métier d'avocat")
                            .objectifSeance("Comprendre le rôle de l'avocat et s'initier à l'argumentation juridique.")
                            .niveauCible("Terminale")
                            .effectifMax(25)
                            .fichePubliee(true)
                            .statutValidation(StatutValidationIntervenant.VALIDE)
                            .build()
            ));
        }

        seedExtraEcolesRegionSenegal();
        seedAndEnrichIntervenantsBiosAndStories();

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
                            .message("La séance du 26 nov. (10h00 – 11h30) avec M. Baila Ndiaye est confirmée : envoyez la convocation aux 12 élèves.")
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
                            .titre("Nouvelle sollicitation d'école")
                            .message("Le Lycée Seydina Limamou Laye souhaite réserver votre créneau du jeudi 3 décembre (10h00 – 11h30). Cliquez pour accepter ou décliner.")
                            .categorie("DEMANDE")
                            .lien("/app/seances?decision=1")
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

        seedBailaPendingFlowAndRegionalEvaluations();
        seedPublications();
        try {
            seedHistoriqueImpact();
        } catch (RuntimeException ex) {
            // Données de démonstration uniquement : ne jamais empêcher le démarrage.
            System.out.println("[DataInitializer] Historique d'impact non initialisé : " + ex.getMessage());
        }
    }

    private void ensureAvatarColumnsAreText() {
        ensurePostgresTablesExist();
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
                "ALTER TABLE intervenants ALTER COLUMN bio TYPE TEXT",
                "ALTER TABLE demandes ADD COLUMN IF NOT EXISTS intervenant_nom VARCHAR(255)",
                "ALTER TABLE demandes ADD COLUMN IF NOT EXISTS rencontre_id BIGINT",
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

    /**
     * Filet de sécurité PostgreSQL / Neon PgBouncer (-pooler) :
     * lorsque Connection.getSchema() renvoie "unknown" derrière un pooler transactionnel,
     * Hibernate ddl-auto peut ignorer la création initiale du schéma. On garantit ici que
     * le schéma public et les 14 tables existent avant toute requête JPA.
     */
    private void ensurePostgresTablesExist() {
        try {
            var ds = jdbcTemplate.getDataSource();
            if (ds == null) return;
            try (var conn = ds.getConnection()) {
                String product = conn.getMetaData().getDatabaseProductName();
                if (product == null || !product.toLowerCase().contains("postgres")) {
                    return;
                }
            }
        } catch (Exception e) {
            return;
        }

        List<String> createTableStatements = List.of(
                "CREATE SCHEMA IF NOT EXISTS public",
                """
                CREATE TABLE IF NOT EXISTS public.users (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    phone VARCHAR(255) NOT NULL UNIQUE,
                    username VARCHAR(255) NOT NULL UNIQUE,
                    first_name VARCHAR(255) NOT NULL,
                    last_name VARCHAR(255) NOT NULL,
                    email VARCHAR(255) NOT NULL UNIQUE,
                    password VARCHAR(255) NOT NULL,
                    avatar_url TEXT,
                    role VARCHAR(50) NOT NULL,
                    statut_validation VARCHAR(50) NOT NULL,
                    enabled BOOLEAN NOT NULL DEFAULT TRUE
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.ecoles (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    nom VARCHAR(255) NOT NULL,
                    type_etablissement VARCHAR(255),
                    ville VARCHAR(255),
                    adresse VARCHAR(255),
                    niveaux VARCHAR(255),
                    filieres VARCHAR(255),
                    nombre_eleves INTEGER,
                    nom_referent VARCHAR(255),
                    fonction_referent VARCHAR(255),
                    email_contact VARCHAR(255),
                    telephone VARCHAR(255),
                    avatar_url TEXT,
                    origine VARCHAR(255),
                    notif_rappel_j2 BOOLEAN DEFAULT TRUE,
                    notif_reponse_intervenant BOOLEAN DEFAULT TRUE,
                    notif_resume_hebdo BOOLEAN DEFAULT FALSE,
                    statut_validation VARCHAR(50) NOT NULL,
                    invitation_token VARCHAR(255) UNIQUE,
                    invitation_expires_at TIMESTAMP,
                    compte_active BOOLEAN NOT NULL DEFAULT FALSE
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.intervenants (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    prenom VARCHAR(255) NOT NULL,
                    nom VARCHAR(255) NOT NULL,
                    email VARCHAR(255),
                    metier VARCHAR(255),
                    entreprise VARCHAR(255),
                    secteur VARCHAR(255),
                    ville VARCHAR(255),
                    avatar_url TEXT,
                    bio TEXT,
                    pourquoi_je_transmets TEXT,
                    personne_inspirante VARCHAR(255),
                    competences_declarees TEXT,
                    objectif_seance TEXT,
                    etape1_accroche TEXT,
                    etape2_atelier TEXT,
                    etape3_echange TEXT,
                    niveau_cible VARCHAR(255),
                    prerequis_logistiques VARCHAR(255),
                    effectif_max INTEGER,
                    precisions_lycee VARCHAR(255),
                    fiche_publiee BOOLEAN DEFAULT TRUE,
                    statut_validation VARCHAR(50) NOT NULL
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.competences (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    libelle VARCHAR(255) NOT NULL UNIQUE,
                    secteur VARCHAR(255),
                    description TEXT
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.disponibilites (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    date DATE NOT NULL,
                    heure_debut TIME NOT NULL,
                    heure_fin TIME NOT NULL,
                    duree_minutes INTEGER,
                    format VARCHAR(255),
                    intervenant_nom VARCHAR(255),
                    ecole_nom VARCHAR(255),
                    nombre_eleves INTEGER,
                    est_passee BOOLEAN DEFAULT FALSE,
                    note_evaluation DOUBLE PRECISION,
                    remarque_evaluation TEXT,
                    destinataire_remarque VARCHAR(255),
                    titre_masterclass VARCHAR(255),
                    secteur VARCHAR(255),
                    competences_visees TEXT,
                    objectif_masterclass TEXT,
                    etape1_accroche TEXT,
                    etape2_atelier TEXT,
                    etape3_echange TEXT,
                    niveau_cible VARCHAR(255),
                    effectif_max INTEGER,
                    prerequis_logistiques TEXT,
                    lien_visio_ou_lieu VARCHAR(255),
                    est_preparee BOOLEAN NOT NULL DEFAULT FALSE,
                    statut VARCHAR(50) NOT NULL
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.rencontres (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    titre VARCHAR(255) NOT NULL,
                    date DATE NOT NULL,
                    date_label VARCHAR(255),
                    heure_debut TIME NOT NULL,
                    plage_horaire VARCHAR(255),
                    duree_minutes INTEGER,
                    nombre_places INTEGER,
                    intervenant_nom VARCHAR(255),
                    organisation VARCHAR(255),
                    ecole_nom VARCHAR(255),
                    secteur VARCHAR(255),
                    format VARCHAR(255),
                    lieu VARCHAR(255),
                    lieu_court VARCHAR(255),
                    groupe VARCHAR(255),
                    convocation_envoyee BOOLEAN DEFAULT FALSE,
                    rappel_texte VARCHAR(255),
                    question1 VARCHAR(255),
                    question2 VARCHAR(255),
                    note_statut VARCHAR(255),
                    note_evaluation DOUBLE PRECISION,
                    statut_validation VARCHAR(50) NOT NULL
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.demandes (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    competence_libelle VARCHAR(255) NOT NULL,
                    classe_ou_groupe VARCHAR(255) NOT NULL,
                    nombre_eleves INTEGER,
                    date_souhaitee DATE,
                    message TEXT,
                    rencontre_id BIGINT,
                    intervenant_nom VARCHAR(255),
                    statut VARCHAR(50) NOT NULL
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.eleves (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    prenom VARCHAR(255) NOT NULL,
                    nom VARCHAR(255) NOT NULL,
                    classe VARCHAR(255),
                    filiere VARCHAR(255),
                    telephone VARCHAR(255),
                    email_parent VARCHAR(255),
                    email_eleve VARCHAR(255),
                    est_mineur BOOLEAN NOT NULL DEFAULT TRUE,
                    consentement_ok BOOLEAN NOT NULL DEFAULT FALSE,
                    statut_seance VARCHAR(255),
                    presence_label VARCHAR(255),
                    prochaine_seance_date VARCHAR(255),
                    prochaine_seance_metier VARCHAR(255),
                    prochaine_seance_format VARCHAR(255),
                    convocation_envoyee BOOLEAN DEFAULT FALSE,
                    motif_statut VARCHAR(255),
                    bilan_note INTEGER,
                    bilan_seance VARCHAR(255),
                    bilan_mentor TEXT,
                    bilan_eleve TEXT,
                    bilan_piste VARCHAR(255),
                    bilan_court VARCHAR(255)
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.accords_parentaux (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    eleve_id BIGINT,
                    eleve_nom VARCHAR(255),
                    eleve_classe VARCHAR(255),
                    ecole_nom VARCHAR(255),
                    nom_parent VARCHAR(255),
                    telephone_parent VARCHAR(255),
                    statut VARCHAR(50) NOT NULL,
                    forme VARCHAR(50),
                    document_url TEXT,
                    sign_token VARCHAR(255) UNIQUE,
                    commentaire TEXT,
                    date_recueil TIMESTAMP
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.evaluations (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    eleve_id BIGINT,
                    eleve_nom VARCHAR(255),
                    rencontre_id BIGINT,
                    disponibilite_id BIGINT,
                    seance_titre VARCHAR(255),
                    ecole_nom VARCHAR(255),
                    intervenant_nom VARCHAR(255),
                    auteur_role VARCHAR(255),
                    note INTEGER,
                    clarte INTEGER,
                    competences_transmises TEXT,
                    competences_non_atteintes TEXT,
                    retour_eleve TEXT,
                    piste_orientation VARCHAR(255),
                    contenu TEXT,
                    date_evaluation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.cartes_jerejef (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    ecole_nom VARCHAR(255) NOT NULL,
                    ville VARCHAR(255),
                    classe_label VARCHAR(255) NOT NULL,
                    enseignant_nom VARCHAR(255),
                    intervenant_id BIGINT,
                    intervenant_nom VARCHAR(255) NOT NULL,
                    intervenant_entreprise VARCHAR(255),
                    secteur VARCHAR(255),
                    seance_titre VARCHAR(255),
                    evaluation_id BIGINT,
                    rencontre_id BIGINT,
                    eleves_touches INTEGER DEFAULT 20,
                    message_gratitude TEXT NOT NULL,
                    mot_des_eleves TEXT,
                    motif_palette VARCHAR(255),
                    date_envoi TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.notifications (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    role_cible VARCHAR(30) NOT NULL,
                    titre VARCHAR(255) NOT NULL,
                    message VARCHAR(1000),
                    categorie VARCHAR(40),
                    lien VARCHAR(120),
                    lu BOOLEAN NOT NULL DEFAULT FALSE,
                    date_creation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.publications (
                    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP,
                    deleted BOOLEAN NOT NULL DEFAULT FALSE,
                    version BIGINT DEFAULT 0,
                    type VARCHAR(255) NOT NULL,
                    auteur_id BIGINT,
                    auteur_nom VARCHAR(255) NOT NULL,
                    auteur_role VARCHAR(255) NOT NULL,
                    auteur_organisation VARCHAR(255),
                    auteur_avatar_url TEXT,
                    titre VARCHAR(255),
                    contenu TEXT NOT NULL,
                    lien_url VARCHAR(255),
                    lien_label VARCHAR(255),
                    evenement_date VARCHAR(255),
                    evenement_lieu VARCHAR(255),
                    intervenant_id BIGINT,
                    intervenant_nom VARCHAR(255),
                    carte_jerejef_id BIGINT,
                    arbre_mentor VARCHAR(255),
                    arbre_mentor_org VARCHAR(255),
                    arbre_titre VARCHAR(255),
                    arbre_rendez_vous TEXT,
                    arbre_sujets TEXT,
                    arbre_classes TEXT,
                    epingle BOOLEAN NOT NULL DEFAULT FALSE
                )""",
                """
                CREATE TABLE IF NOT EXISTS public.publication_reactions (
                    publication_id BIGINT NOT NULL REFERENCES public.publications(id) ON DELETE CASCADE,
                    user_id BIGINT
                )"""
        );

        for (String sql : createTableStatements) {
            jdbcTemplate.execute(sql);
        }
    }

    /** Premières publications du fil d'actualité (seulement si le fil est vide). */
    private void seedPublications() {
        if (publicationRepository.count() > 0) {
            return;
        }
        User fondation = userRepository.findByEmail("samirath@tisseurdudestin.sn").orElse(null);
        User baila = userRepository.findByEmail("baila.ndiaye@gmail.com").orElse(null);
        String fondationNom = fondation != null ? fondation.getFullName() : "Fondation M";
        Long fondationId = fondation != null ? fondation.getId() : null;

        publicationRepository.save(Publication.builder()
                .type("EVENEMENT").auteurId(fondationId).auteurNom(fondationNom).auteurRole("FONDATION")
                .auteurOrganisation("Fondation M").epingle(true)
                .titre("Gala annuel des Tisseurs de destin 2026")
                .contenu("Grande soirée réunissant les délégations des lycées partenaires, les intervenants bénévoles et les entreprises mécènes, avec la remise des Trophées Jërëjëf. Chaque établissement peut inscrire une délégation de 5 élèves ambassadeurs et 2 enseignants référents.")
                .evenementDate("Samedi 19 décembre 2026 · 18h30")
                .evenementLieu("Grand Théâtre National, Dakar")
                .build());

        publicationRepository.save(Publication.builder()
                .type("EVENEMENT").auteurId(fondationId).auteurNom(fondationNom).auteurRole("FONDATION")
                .auteurOrganisation("Fondation M")
                .titre("Forum « Au pied de l'arbre à palabres »")
                .contenu("Trois journées portes ouvertes inter-établissements : les professionnels installent leurs ateliers directement dans les cours des lycées. Les écoles peuvent réserver un créneau dédié dès maintenant.")
                .evenementDate("10 – 14 janvier 2027")
                .evenementLieu("Dakar · Thiès · Ziguinchor")
                .lienUrl("/app/reserver").lienLabel("Réserver un créneau")
                .build());

        if (baila != null) {
            publicationRepository.save(Publication.builder()
                    .type("SPOTLIGHT").auteurId(fondationId).auteurNom(fondationNom).auteurRole("FONDATION")
                    .auteurOrganisation("Fondation M")
                    .intervenantNom(baila.getFullName())
                    .titre("Merci à " + baila.getFullName())
                    .contenu("Depuis la rentrée, il ouvre les coulisses des réseaux mobiles aux élèves de Terminale. Ses séances font partie des mieux notées du programme : merci pour votre temps et votre générosité !")
                    .build());
        }
    }

    private void seedExtraEcolesRegionSenegal() {
        List<Ecole> extras = List.of(
                Ecole.builder()
                        .nom("Lycée Blaise Diagne")
                        .typeEtablissement("Public")
                        .ville("Dakar")
                        .adresse("Canal IV, Fass-Gueule Tapée, Dakar")
                        .niveaux("Lycée")
                        .filieres("S1,S2,L1,L2,T")
                        .nombreEleves(210)
                        .nomReferent("M. Ousmane Diouf")
                        .fonctionReferent("Censeur des études & orientation")
                        .emailContact("orientation@lyceeblaisedaigne.edu.sn")
                        .telephone("77 415 88 20")
                        .origine("Académie de Dakar")
                        .notifRappelJ2(true)
                        .notifReponseIntervenant(true)
                        .notifResumeHebdo(true)
                        .statutValidation(StatutValidationEcole.VALIDE)
                        .build(),
                Ecole.builder()
                        .nom("Lycée Malick Sy de Thiès")
                        .typeEtablissement("Public")
                        .ville("Thiès")
                        .adresse("Avenue Léopold Sédar Senghor, Thiès")
                        .niveaux("Lycée")
                        .filieres("S1,S2,L1,L2")
                        .nombreEleves(185)
                        .nomReferent("Mme Fatimata Cissé")
                        .fonctionReferent("Conseillère pédagogique d'orientation")
                        .emailContact("fatimata.cisse@lyceemalicksy-thies.edu.sn")
                        .telephone("77 522 19 40")
                        .origine("Inspection d'Académie de Thiès")
                        .notifRappelJ2(true)
                        .notifReponseIntervenant(true)
                        .notifResumeHebdo(false)
                        .statutValidation(StatutValidationEcole.VALIDE)
                        .build(),
                Ecole.builder()
                        .nom("Université Iba Der Thiam de Thiès")
                        .typeEtablissement("Université publique")
                        .ville("Thiès")
                        .adresse("Grand Standing, Route de Mbour, Thiès")
                        .niveaux("Université")
                        .filieres("Génie Civil,Réseaux & Télécoms,Agronomie")
                        .nombreEleves(260)
                        .nomReferent("Dr Moussa Sarr")
                        .fonctionReferent("Responsable cellule stages & entreprises")
                        .emailContact("cellule.pro@uidt.edu.sn")
                        .telephone("77 608 33 15")
                        .origine("Demande spontanée site web")
                        .notifRappelJ2(true)
                        .notifReponseIntervenant(true)
                        .notifResumeHebdo(false)
                        .statutValidation(StatutValidationEcole.EN_ATTENTE)
                        .build(),
                Ecole.builder()
                        .nom("Lycée Djignabo Bassène de Ziguinchor")
                        .typeEtablissement("Public")
                        .ville("Ziguinchor")
                        .adresse("Boulevard des 54 Mètres, Ziguinchor")
                        .niveaux("Lycée")
                        .filieres("S1,S2,L2,Agroforesterie")
                        .nombreEleves(172)
                        .nomReferent("M. Landing Sonko")
                        .fonctionReferent("Coordonnateur clubs scientifiques & orientation")
                        .emailContact("landing.sonko@lyceedjignabo-zig.edu.sn")
                        .telephone("77 740 61 92")
                        .origine("Inspection d'Académie de Ziguinchor")
                        .notifRappelJ2(true)
                        .notifReponseIntervenant(true)
                        .notifResumeHebdo(true)
                        .statutValidation(StatutValidationEcole.VALIDE)
                        .build(),
                Ecole.builder()
                        .nom("Université Assane Seck de Ziguinchor")
                        .typeEtablissement("Université publique")
                        .ville("Ziguinchor")
                        .adresse("Quartier Diabir, BP 523, Ziguinchor")
                        .niveaux("Université")
                        .filieres("Agroforesterie,Informatique,Économie & Droit,Santé")
                        .nombreEleves(240)
                        .nomReferent("Pr. Mariama Diémé")
                        .fonctionReferent("Directrice de l'incubateur & insertion")
                        .emailContact("insertion@univ-zig.sn")
                        .telephone("77 812 04 55")
                        .origine("Partenariat régional Casamance")
                        .notifRappelJ2(true)
                        .notifReponseIntervenant(true)
                        .notifResumeHebdo(true)
                        .statutValidation(StatutValidationEcole.VALIDE)
                        .build()
        );

        List<Ecole> existing = ecoleRepository.findAll();
        for (Ecole candidate : extras) {
            boolean present = existing.stream().anyMatch(e ->
                    e.getNom() != null && e.getNom().trim().equalsIgnoreCase(candidate.getNom().trim()));
            if (!present) {
                ecoleRepository.save(candidate);
            }
        }
    }

    private void seedAndEnrichIntervenantsBiosAndStories() {
        List<Intervenant> all = intervenantRepository.findAll();
        boolean hasPendingDemo = all.stream().anyMatch(i ->
                i.getEmail() != null && i.getEmail().equalsIgnoreCase("ousmane.badiane@solairecasamance.sn"));
        if (!hasPendingDemo) {
            Intervenant pendingMentor = intervenantRepository.save(Intervenant.builder()
                    .prenom("Ousmane")
                    .nom("Badiane")
                    .email("ousmane.badiane@solairecasamance.sn")
                    .metier("Ingénieur énergies solaires")
                    .entreprise("Senelec · Pôle Renouvelables")
                    .secteur("Énergie")
                    .ville("Ziguinchor")
                    .avatarUrl("/images/editorial/alumni-khady.jpg")
                    .competencesDeclarees("Dimensionner une centrale solaire et électrifier un dispensaire rural")
                    .objectifSeance("Comprendre comment un panneau photovoltaïque alimente un village ou une PME en Casamance et découvrir les métiers de la transition énergétique.")
                    .etape1Accroche("Quiz visuel : combien de panneaux faut-il pour faire tourner une salle informatique de lycée à Ziguinchor ?")
                    .etape2Atelier("Calcul pratique en binômes sur une mini-installation solaire avec batterie et onduleur.")
                    .etape3Echange("Parcours BTS électrotechnique, écoles d'ingénieurs à Thiès et Dakar, et débouchés au Sénégal.")
                    .niveauCible("Terminale")
                    .effectifMax(28)
                    .fichePubliee(false)
                    .statutValidation(StatutValidationIntervenant.EN_ATTENTE)
                    .build());
            all = intervenantRepository.findAll();
        }

        boolean changed = false;
        for (int idx = 0; idx < all.size(); idx++) {
            Intervenant inter = all.get(idx);
            String nomLower = (inter.getNom() != null ? inter.getNom() : "").toLowerCase();
            String prenomLower = (inter.getPrenom() != null ? inter.getPrenom() : "").toLowerCase();
            String curAvatar = inter.getAvatarUrl() != null ? inter.getAvatarUrl().trim() : "";

            if (prenomLower.contains("mariama") && nomLower.contains("sow")
                    && (curAvatar.isEmpty() || "/images/editorial/atelier-finance.jpg".equals(curAvatar))) {
                inter.setAvatarUrl("/images/editorial/mentor-mariama-finance.jpg");
                changed = true;
            } else if (prenomLower.contains("ibrahima") && nomLower.contains("faye")
                    && (curAvatar.isEmpty() || "/images/editorial/atelier-medecine.jpg".equals(curAvatar))) {
                inter.setAvatarUrl("/images/editorial/mentor-ibrahima-medecin.jpg");
                changed = true;
            } else if (prenomLower.contains("cheikh") && nomLower.contains("gaye")
                    && (curAvatar.isEmpty() || "/images/editorial/atelier-droit.jpg".equals(curAvatar))) {
                inter.setAvatarUrl("/images/editorial/mentor-cheikh-avocat.jpg");
                changed = true;
            } else if (prenomLower.contains("baila") && nomLower.contains("ndiaye") && curAvatar.isEmpty()) {
                inter.setAvatarUrl("/images/editorial/atelier-telecom.jpg");
                changed = true;
            } else if (prenomLower.contains("awa") && nomLower.contains("diop") && curAvatar.isEmpty()) {
                inter.setAvatarUrl("/images/editorial/atelier-agronomie.jpg");
                changed = true;
            }

            if (inter.getPourquoiJeTransmets() == null || inter.getPourquoiJeTransmets().isBlank()) {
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
                    inter.setPersonneInspirante("M. Lamine Sadio · Enseignant de physique à Ziguinchor");
                    inter.setPourquoiJeTransmets("Au lycée Djignabo de Ziguinchor, mon professeur de physique a démonté une lampe solaire devant nous : ma vocation est née ce matin-là.");
                }
                changed = true;
            }

            int words = inter.getBio() == null || inter.getBio().isBlank()
                    ? 0
                    : inter.getBio().trim().split("\\s+").length;
            if (words < 200) {
                inter.setBio(buildRichMentorBio(nomLower, inter.getPrenom(), inter.getNom()));
                changed = true;
            }
        }
        if (changed) {
            intervenantRepository.saveAll(all);
        }
    }

    private String buildRichMentorBio(String nomLower, String prenom, String nom) {
        if (nomLower.contains("ndiaye")) {
            return "Né à Kaolack et formé à l'École Supérieure Polytechnique de Dakar après un baccalauréat scientifique obtenu dans un lycée public, Baila Ndiaye exerce depuis plus de dix ans comme ingénieur architecture réseaux et sécurité mobile chez Orange au Sénégal. Au quotidien, il pilote la résilience des infrastructures 4G et 5G qui relient des millions d'usagers, d'entreprises et de services essentiels entre Dakar, Thiès, Saint-Louis et la Casamance.\n\n"
                    + "Passionné par la vulgarisation technique, il s'engage chaque mois au sein du programme de mécénat de compétences d'Orange, qui mobilise cinq collaborateurs bénévoles par mois auprès des collèges, lycées et universités partenaires de la Fondation M. Lorsqu'il entre dans une salle de classe, il refuse les discours théoriques abstraits : il apporte des schémas réels d'antennes-relais, décortique le trajet d'un message WhatsApp en quelques millisecondes et fait travailler les élèves en petits groupes sur la détection des fraudes numériques et la protection des données personnelles.\n\n"
                    + "Convaincu que le talent est présent dans chaque quartier de Guédiawaye, Pikine, Thiès ou Ziguinchor mais que l'information sur les filières scientifiques arrive souvent trop tard, il prend toujours le temps de détailler les passerelles concrètes après le baccalauréat : licences publiques, écoles d'ingénieurs sénégalaises, bourses d'excellence, certifications réseaux et premiers stages en opérateur télécom. Son objectif à chaque rencontre de quatre-vingt-dix minutes est simple : qu'aucun élève ne se dise plus jamais que les métiers de la tech sont réservés aux autres.";
        }
        if (nomLower.contains("sow")) {
            return "Originaire de Saint-Louis, Mariama Sow a découvert très tôt la rigueur et l'impact humain de la gestion financière aux côtés des femmes entrepreneures de son quartier avant de poursuivre un Master en Banque, Finance et Ingénierie Économique à Dakar. Aujourd'hui chargée de clientèle entreprises et conseillère en éducation financière à la Banque Atlantique, elle accompagne quotidiennement des PME sénégalaises, des coopératives artisanales et de jeunes porteurs de projets dans la structuration de leur trésorerie et de leurs investissements.\n\n"
                    + "Au sein de Tisseurs de destin, Mariama anime des ateliers vivants et concrets où les lycéens et étudiants apprennent à construire un vrai budget mensuel, à distinguer épargne de précaution, investissement productif et coût réel d'un crédit, et à lire les indicateurs clés qui font vivre une entreprise locale. En faisant manipuler des cas pratiques inspirés de commerces, de studios créatifs ou d'exploitations agricoles du Sénégal, elle démystifie les chiffres et montre que la finance est avant tout un outil d'autonomie et de décision.\n\n"
                    + "Particulièrement attentive à la confiance des jeunes filles face aux carrières économiques et bancaires, elle partage sans filtre ses propres doutes d'étudiante, ses premiers entretiens de stage à Dakar et les compétences comportementales recherchées aujourd'hui par les directions financières en Afrique de l'Ouest : intégrité, écoute active, clarté d'analyse et esprit d'équipe.";
        }
        if (nomLower.contains("faye")) {
            return "Médecin urgentiste à l'Hôpital Principal de Dakar après un externat et un internat exigeants menés entre Dakar et Thiès, le docteur Ibrahima Faye consacre sa carrière à la prise en charge des urgences vitales et à la formation des jeunes générations aux gestes de premiers secours. Habitué au travail d'équipe sous pression, il coordonne au quotidien médecins, infirmiers, ambulanciers et techniciens biomédicaux autour d'une même exigence : sauver des vies avec sang-froid, méthode et humanité.\n\n"
                    + "Pendant ses séances Tisseurs de destin, il transforme la salle de classe en véritable terrain d'expérimentation pratique. Après quinze minutes d'échange sincère sur la réalité des études médicales et paramédicales au Sénégal, les élèves passent immédiatement à l'action : alerte structurée des secours, position latérale de sécurité, compression d'urgence et initiation au massage cardiaque. Chaque jeune expérimente concrètement la coordination d'une équipe soignante.\n\n"
                    + "Ibrahima tient tout particulièrement à élargir le regard des lycéens sur la diversité des métiers de la santé : au-delà du médecin, il met en lumière les parcours d'infirmier d'État, de sage-femme, de biologiste médical, de kinésithérapeute ou d'ingénieur biomédical, accessibles dans les facultés et écoles publiques de Dakar, Thiès, Saint-Louis et Ziguinchor. Il repart de chaque lycée avec la fierté d'avoir éveillé à la fois des vocations soignantes et des citoyens capables d'agir.";
        }
        if (nomLower.contains("diop")) {
            return "Ingénieure agronome diplômée de l'École Nationale Supérieure d'Agriculture de Thiès et originaire du Sénégal oriental, Awa Diop accompagne depuis huit ans la transition agroécologique et la modernisation des filières agricoles au sein de la Sodefitex, entre Dakar, Tambacounda et la Casamance. Son métier se situe au croisement de la science des sols, de la gestion raisonnée de l'eau, des capteurs climatiques et de l'entrepreneuriat rural à forte valeur ajoutée.\n\n"
                    + "Face aux collégiens, lycéens et étudiants qu'elle rencontre avec la Fondation M, Awa déconstruit avec passion les clichés qui entourent encore l'agriculture. Elle montre comment l'agronomie moderne mobilise la biologie, l'énergie solaire, la cartographie satellite et la transformation agroalimentaire locale pour bâtir la souveraineté alimentaire du Sénégal. Durant son atelier pratique de quarante-cinq minutes, les élèves diagnostiquent ensemble une parcelle maraîchère, choisissent un système d'irrigation goutte-à-goutte économe et imaginent la chaîne de transformation d'un produit du terroir jusqu'aux marchés urbains.\n\n"
                    + "Engagée pour que la jeunesse voie nos terroirs comme des terres d'innovation et d'emplois qualifiés, elle guide les élèves vers les filières scientifiques, les instituts supérieurs d'enseignement professionnel et les facultés d'agronomie de Thiès, Dakar et Ziguinchor, en répondant avec bienveillance à chacune de leurs questions.";
        }
        if (nomLower.contains("gaye")) {
            return "Avocat inscrit au Barreau de Dakar après des études secondaires à Ziguinchor puis un cursus complet à la Faculté des Sciences Juridiques et Politiques de l'UCAD, Maître Cheikh Gaye exerce en droit des affaires, droit du travail et accompagnement juridique des jeunes entreprises sénégalaises. Ancien timide qui redoutait de prendre la parole en classe de Seconde, il a trouvé dans l'art oratoire et la rigueur du raisonnement juridique un levier puissant pour défendre l'équité et sécuriser les projets économiques.\n\n"
                    + "Lorsqu'il intervient dans les lycées et universités partenaires de Tisseurs de destin, Maître Gaye refuse les cours magistraux : il organise en quarante-cinq minutes un véritable prétoire miniature au cœur de la classe. Répartis en équipes de défense, de partie civile et de médiateurs autour d'un cas concret inspiré de la vie quotidienne ou du monde de l'entreprise, les élèves apprennent à écouter la partie adverse, structurer trois arguments clairs et convaincre avec calme et respect.\n\n"
                    + "À travers cet exercice fondateur, il révèle toute l'étendue des carrières juridiques au Sénégal : avocat, magistrat, juriste d'entreprise, notaire, greffier ou spécialiste de la propriété intellectuelle, tout en transmettant une compétence universelle précieuse dans n'importe quel futur métier : la maîtrise d'une parole juste, construite et responsable.";
        }
        return "Formé au Sénégal dans l'enseignement public avant de rejoindre le secteur de l'ingénierie énergétique en Casamance, "
                + (prenom != null ? prenom : "Ousmane") + " " + (nom != null ? nom : "Badiane")
                + " conçoit et déploie des solutions photovoltaïques hybrides destinées aux établissements scolaires, aux centres de santé et aux unités de transformation agricole entre Ziguinchor, Kolda et Thiès. Au quotidien, son travail allie études d'ensoleillement, dimensionnement électrique sur le terrain, maintenance préventive et formation de jeunes techniciens locaux.\n\n"
                + "En rejoignant Tisseurs de destin, il souhaite montrer concrètement aux élèves de Troisième à la Terminale ainsi qu'aux étudiants universitaires que la transition énergétique africaine se construit dès aujourd'hui avec des compétences locales accessibles après le baccalauréat. Ses séances privilégient toujours la manipulation réelle : lire la fiche technique d'un panneau solaire, calculer l'autonomie d'une batterie pour une salle informatique et comprendre les règles essentielles de sécurité électrique en entreprise.\n\n"
                + "Profondément attaché à l'égalité des chances entre Dakar et les régions, il partage avec transparence son propre cheminement académique, les débouchés immédiats des filières électrotechniques et énergies renouvelables au Sénégal, et les qualités humaines qui font la différence lors d'un premier recrutement en entreprise.";
    }

    private void seedBailaPendingFlowAndRegionalEvaluations() {
        // S'assure que M. Baila Ndiaye a bien une demande EN_ATTENTE liée à une séance EN_ATTENTE (en gris dans le calendrier) prête pour la démo live !
        LocalDate demoDate = LocalDate.of(2026, 12, 3);
        Rencontre pendingBaila = rencontreRepository.findAll().stream()
                .filter(r -> demoDate.equals(r.getDate())
                        && r.getIntervenantNom() != null
                        && r.getIntervenantNom().toLowerCase().contains("baila"))
                .findFirst()
                .orElse(null);

        if (pendingBaila == null) {
            pendingBaila = rencontreRepository.save(Rencontre.builder()
                    .titre("Réseaux mobiles 5G & cybersécurité en entreprise")
                    .date(demoDate)
                    .dateLabel("Jeudi 3 décembre")
                    .heureDebut(LocalTime.of(10, 0))
                    .plageHoraire("10h00 – 11h30")
                    .dureeMinutes(90)
                    .nombrePlaces(26)
                    .intervenantNom("M. Baila Ndiaye")
                    .organisation("Orange")
                    .ecoleNom("Lycée Seydina Limamou Laye")
                    .secteur("Numérique")
                    .format("En ligne")
                    .lieu("Visioconférence · Salle informatique du Lycée Limamou Laye")
                    .lieuCourt("en ligne")
                    .groupe("Terminale S2, Première S1 · Numérique")
                    .convocationEnvoyee(false)
                    .rappelTexte("En attente de l'accord de M. Baila Ndiaye.")
                    .question1("Comment fonctionne concrètement le cœur d'un réseau 5G chez Orange ?")
                    .question2("Quelles compétences techniques et humaines préparer dès le lycée pour devenir ingénieur réseau ?")
                    .statutValidation(StatutRencontre.EN_ATTENTE)
                    .build());
        }

        // Met à jour la demande initiale si elle n'avait pas intervenantNom ni rencontreId
        final Long linkedRencId = pendingBaila.getId();
        List<Demande> allDemandes = demandeRepository.findAll();
        boolean hasBailaDemande = false;
        for (Demande d : allDemandes) {
            if (demoDate.equals(d.getDateSouhaitee())
                    && (d.getIntervenantNom() == null || d.getIntervenantNom().toLowerCase().contains("baila"))) {
                hasBailaDemande = true;
                boolean dirty = false;
                if (d.getIntervenantNom() == null || d.getIntervenantNom().isBlank()) {
                    d.setIntervenantNom("M. Baila Ndiaye");
                    dirty = true;
                }
                if (d.getRencontreId() == null) {
                    d.setRencontreId(linkedRencId);
                    dirty = true;
                }
                if (dirty) demandeRepository.save(d);
            }
        }
        if (!hasBailaDemande) {
            demandeRepository.save(Demande.builder()
                    .competenceLibelle("Réseaux mobiles 5G & cybersécurité en entreprise")
                    .classeOuGroupe("Terminale S2, Première S1 · Lycée Seydina Limamou Laye")
                    .nombreEleves(26)
                    .dateSouhaitee(demoDate)
                    .intervenantNom("M. Baila Ndiaye")
                    .rencontreId(linkedRencId)
                    .message("Mme Hélène Lemare souhaite inviter M. Baila Ndiaye (Orange) le jeudi 3 décembre de 10h00 à 11h30 pour préparer les classes de Terminale S2 et Première S1 aux compétences d'entreprise.")
                    .statut(StatutDemande.EN_ATTENTE)
                    .build());
        }

        // Marque le créneau du 3 déc. de Baila comme réservé par le Lycée Seydina Limamou Laye (affiché en gris tant que la rencontre est EN_ATTENTE)
        disponibiliteRepository.findAll().stream()
                .filter(slot -> demoDate.equals(slot.getDate())
                        && slot.getIntervenantNom() != null
                        && slot.getIntervenantNom().toLowerCase().contains("baila"))
                .findFirst()
                .ifPresent(slot -> {
                    if (slot.getEcoleNom() == null || slot.getEcoleNom().isBlank()) {
                        slot.setEcoleNom("Lycée Seydina Limamou Laye");
                        slot.setNombreEleves(26);
                        slot.setStatut(StatutDisponibilite.RESERVEE);
                        disponibiliteRepository.save(slot);
                    }
                });

        // Ajoute aussi un créneau LIBRE futur supplémentaire pour M. Baila afin que Mme Lemare puisse toujours réserver en live !
        LocalDate extraLibreDate = LocalDate.of(2026, 12, 11);
        boolean hasExtraLibre = disponibiliteRepository.findAll().stream()
                .anyMatch(s -> extraLibreDate.equals(s.getDate())
                        && s.getIntervenantNom() != null
                        && s.getIntervenantNom().toLowerCase().contains("baila"));
        if (!hasExtraLibre) {
            disponibiliteRepository.save(Disponibilite.builder()
                    .date(extraLibreDate)
                    .heureDebut(LocalTime.of(9, 30))
                    .heureFin(LocalTime.of(11, 0))
                    .dureeMinutes(90)
                    .format("Présentiel")
                    .intervenantNom("M. Baila Ndiaye")
                    .titreMasterclass("Architecture 5G, fibre optique & cybersécurité au quotidien")
                    .secteur("Numérique")
                    .competencesVisees("Architecture d'un réseau mobile, Détection des arnaques Mobile Money, Métiers ingénieur télécoms")
                    .effectifMax(30)
                    .estPreparee(true)
                    .estPassee(false)
                    .statut(StatutDisponibilite.LIBRE)
                    .build());
        }

        // Ajoute des évaluations régionales (Thiès & Ziguinchor + Banque Atlantique) pour nourrir le Pagne Manjak et les notes de satisfaction de tous les intervenants
        List<Evaluation> existingEvals = evaluationRepository.findAll();
        List<Evaluation> regionalEvals = List.of(
                Evaluation.builder()
                        .ecoleNom("Lycée Malick Sy de Thiès")
                        .intervenantNom("M. Baila Ndiaye")
                        .seanceTitre("Infrastructures télécoms & métiers d'ingénieur réseau")
                        .auteurRole("ECOLE")
                        .note(5)
                        .clarte(5)
                        .competencesTransmises("Trajet d'un paquet mobile;Sécurité des comptes numériques;Parcours ESP Dakar & UIDT Thiès")
                        .retourEleve("Voir un ingénieur d'Orange nous expliquer concrètement son métier nous a donné confiance pour viser Polytechnique.")
                        .pisteOrientation("Réseaux & Télécommunications (UIDT Thiès)")
                        .contenu("Séance exceptionnelle avec 29 élèves de Terminale S1 et S2 très engagés.")
                        .dateEvaluation(LocalDateTime.of(2026, 11, 18, 11, 45))
                        .build(),
                Evaluation.builder()
                        .ecoleNom("Lycée Malick Sy de Thiès")
                        .intervenantNom("Mme Mariama Sow")
                        .seanceTitre("Gérer un budget, épargner et financer un projet")
                        .auteurRole("ECOLE")
                        .note(5)
                        .clarte(5)
                        .competencesTransmises("Construire un budget prévisionnel;Épargne vs crédit;Métiers de la banque")
                        .retourEleve("Grâce à l'atelier pratique de Mme Sow, toute la classe sait bâtir le budget d'un mini-projet.")
                        .pisteOrientation("Banque, Finance & Gestion")
                        .contenu("Exemples concrets et pédagogie remarquable auprès des élèves de Seconde et Première.")
                        .dateEvaluation(LocalDateTime.of(2026, 11, 20, 16, 10))
                        .build(),
                Evaluation.builder()
                        .ecoleNom("Lycée Djignabo Bassène de Ziguinchor")
                        .intervenantNom("Mme Awa Diop")
                        .seanceTitre("Agroécologie, irrigation solaire & transformation en Casamance")
                        .auteurRole("ECOLE")
                        .note(5)
                        .clarte(5)
                        .competencesTransmises("Diagnostic d'une parcelle;Irrigation solaire goutte-à-goutte;Chaîne de valeur fruitière")
                        .retourEleve("On a compris qu'avec l'agronomie moderne on peut créer des entreprises prospères ici même à Ziguinchor.")
                        .pisteOrientation("Agroforesterie · Université Assane Seck")
                        .contenu("27 élèves captivés, cas pratique directement ancré dans la réalité de la Casamance.")
                        .dateEvaluation(LocalDateTime.of(2026, 11, 21, 12, 15))
                        .build(),
                Evaluation.builder()
                        .ecoleNom("Université Assane Seck de Ziguinchor")
                        .intervenantNom("Me Cheikh Gaye")
                        .seanceTitre("Droit de l'entreprise, contrats & prise de parole")
                        .auteurRole("ECOLE")
                        .note(5)
                        .clarte(5)
                        .competencesTransmises("Rédiger les clauses clés d'un contrat;Négociation raisonnée;Débouchés du barreau")
                        .retourEleve("Entendre un ancien lycéen de Ziguinchor devenu avocat au Barreau de Dakar a boosté toute notre promotion.")
                        .pisteOrientation("Droit des affaires & conseil juridique")
                        .contenu("34 étudiants en Licence 2 Droit ont participé à l'exercice de plaidoirie.")
                        .dateEvaluation(LocalDateTime.of(2026, 11, 22, 17, 0))
                        .build()
        );
        for (Evaluation cand : regionalEvals) {
            boolean exists = existingEvals.stream().anyMatch(ev ->
                    cand.getEcoleNom().equalsIgnoreCase(ev.getEcoleNom() != null ? ev.getEcoleNom() : "")
                            && cand.getIntervenantNom().equalsIgnoreCase(ev.getIntervenantNom() != null ? ev.getIntervenantNom() : ""));
            if (!exists) {
                evaluationRepository.save(cand);
            }
        }
    }

    /**
     * Graphes d'impact : séances terminées réparties sur les 12 derniers mois (dates relatives à aujourd'hui),
     * avec la ventilation filles / garçons. Ventile aussi les séances réalisées existantes qui ne l'ont pas encore.
     */
    private void seedHistoriqueImpact() {
        LocalDate today = LocalDate.now();
        record H(int moisAvant, int jour, String titre, String intervenant, String organisation,
                 String ecole, String secteur, int places, int filles) {}
        List<H> historique = List.of(
                new H(11, 12, "Découvrir les métiers du numérique", "M. Baila Ndiaye", "Orange", "Lycée Seydina Limamou Laye", "Numérique", 28, 13),
                new H(10, 8, "Premiers secours au lycée", "Dr Ibrahima Faye", "Hôpital Principal de Dakar", "Lycée Blaise Diagne", "Santé", 30, 18),
                new H(9, 15, "Budget et épargne pour les jeunes", "Mme Mariama Sow", "Banque Atlantique", "Lycée Malick Sy de Thiès", "Finance", 26, 14),
                new H(8, 10, "Agriculture durable en Casamance", "Mme Awa Diop", "Sodefitex", "Lycée Djignabo Bassène de Ziguinchor", "Agriculture", 32, 15),
                new H(7, 6, "Plaider et négocier : premiers pas", "Me Cheikh Gaye", "Barreau de Dakar", "Université Iba Der Thiam de Thiès", "Droit", 34, 19),
                new H(6, 14, "Cybersécurité au quotidien", "M. Baila Ndiaye", "Orange", "Université Cheikh Anta Diop · ESP Dakar", "Numérique", 36, 12),
                new H(5, 9, "Le métier de soignant", "Dr Ibrahima Faye", "Hôpital Principal de Dakar", "Lycée Djignabo Bassène de Ziguinchor", "Santé", 29, 17),
                new H(4, 20, "Comprendre un crédit", "Mme Mariama Sow", "Banque Atlantique", "Lycée Seydina Limamou Laye", "Finance", 31, 16),
                new H(3, 11, "Réseaux 5G et métiers d'ingénieur", "M. Baila Ndiaye", "Orange", "Lycée Malick Sy de Thiès", "Numérique", 33, 15),
                new H(2, 7, "De la graine à la récolte", "Mme Awa Diop", "Sodefitex", "Université Iba Der Thiam de Thiès", "Agriculture", 27, 13),
                new H(1, 13, "Prise de parole et droit des affaires", "Me Cheikh Gaye", "Barreau de Dakar", "Lycée Blaise Diagne", "Droit", 35, 20),
                new H(1, 21, "Coder sa première application", "M. Baila Ndiaye", "Orange", "Lycée Djignabo Bassène de Ziguinchor", "Numérique", 30, 16)
        );

        List<Rencontre> existantes = rencontreRepository.findAll();
        for (H h : historique) {
            LocalDate mois = today.minusMonths(h.moisAvant());
            LocalDate date = mois.withDayOfMonth(Math.min(h.jour(), mois.lengthOfMonth()));
            boolean dejaLa = existantes.stream().anyMatch(r -> h.titre().equals(r.getTitre()));
            if (dejaLa) continue;
            rencontreRepository.save(Rencontre.builder()
                    .titre(h.titre())
                    .date(date)
                    .heureDebut(LocalTime.of(10, 0))
                    .plageHoraire("10h00 – 11h30")
                    .dureeMinutes(90)
                    .nombrePlaces(h.places())
                    .nombreFilles(h.filles())
                    .nombreGarcons(h.places() - h.filles())
                    .intervenantNom(h.intervenant())
                    .organisation(h.organisation())
                    .ecoleNom(h.ecole())
                    .secteur(h.secteur())
                    .format("Présentiel")
                    .noteEvaluation(4.6)
                    .statutValidation(StatutRencontre.TERMINEE)
                    .build());
        }

        // Séances déjà réalisées sans ventilation : répartition de démonstration (≈ 45 à 63 % de filles).
        for (Rencontre r : rencontreRepository.findAll()) {
            boolean realisee = r.getStatutValidation() == StatutRencontre.TERMINEE
                    || (r.getStatutValidation() == StatutRencontre.VALIDEE && r.getDate() != null && !r.getDate().isAfter(today));
            if (!realisee || r.getNombreFilles() != null || r.getNombreGarcons() != null) continue;
            int places = r.getNombrePlaces() != null ? r.getNombrePlaces() : 0;
            if (places <= 0) continue;
            double ratio = 0.45 + ((r.getId() != null ? r.getId() : 0) % 7) * 0.03;
            int filles = (int) Math.round(places * ratio);
            r.setNombreFilles(filles);
            r.setNombreGarcons(places - filles);
            rencontreRepository.save(r);
        }
    }

    private void seedUserIfAbsent(String username, String email, String firstName, String lastName, String phone, Role role) {
        if (userRepository.existsByEmail(email) || userRepository.existsByUsername(username)) {
            return;
        }
        if (userRepository.existsByPhone(phone)) {
            // Un autre compte utilise déjà ce numéro (colonne phone unique) : on n'interrompt pas le démarrage.
            System.out.println("[DataInitializer] Seed ignoré pour '" + username + "' : le téléphone " + phone + " est déjà utilisé par un autre compte.");
            return;
        }
        {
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
}
