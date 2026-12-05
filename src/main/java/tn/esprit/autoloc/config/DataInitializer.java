package tn.esprit.autoloc.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.repository.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Données de test, insérées seulement si la base est vide. */
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final IAgenceRepository agences;
    private final IEquipementRepository equipements;
    private final IVehiculeRepository vehicules;
    private final IClientRepository clients;
    private final IReservationRepository reservations;
    private final IMaintenanceRepository maintenances;

    @Override
    @Transactional
    public void run(String... args) {
        if (agences.count() > 0) {
            return;
        }
        Agence tunis = agence("Agence Tunis Centre", "Tunis");
        Agence sousse = agence("Agence Sousse", "Sousse");
        agence("Agence Sfax", "Sfax");

        Equipement gps = equipement("GPS");
        Equipement clim = equipement("Climatisation");
        Equipement siege = equipement("Siège bébé");

        Vehicule clio = vehicule("120TU1001", "Renault", "Clio", CategorieVehicule.CITADINE,
                "90", StatutVehicule.DISPONIBLE, tunis, List.of(gps, clim));
        vehicule("121TU2002", "Peugeot", "3008", CategorieVehicule.SUV,
                "180", StatutVehicule.DISPONIBLE, tunis, List.of(gps, clim, siege));
        Vehicule passat = vehicule("122TU3003", "Volkswagen", "Passat", CategorieVehicule.BERLINE,
                "150", StatutVehicule.MAINTENANCE, sousse, List.of(clim));
        vehicule("123TU4004", "Citroen", "Berlingo", CategorieVehicule.UTILITAIRE,
                "110", StatutVehicule.DISPONIBLE, null, List.of());

        Client client = new Client();
        client.setNom("Ben Ali");
        client.setPrenom("Sami");
        client.setEmail("sami@example.com");
        client.setTelephone("20000000");
        client.setNumPermis("P123456");
        client.setDateInscription(LocalDate.of(2026, 1, 10));
        clients.save(client);

        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setVehicule(clio);
        reservation.setDateDebut(LocalDate.of(2026, 11, 1));
        reservation.setDateFin(LocalDate.of(2026, 11, 5));
        reservation.setStatut(StatutReservation.TERMINEE);
        reservations.save(reservation);

        Maintenance maintenance = new Maintenance();
        maintenance.setVehicule(passat);
        maintenance.setDateDebut(LocalDate.of(2026, 12, 1));
        maintenance.setDateFin(LocalDate.of(2026, 12, 10));
        maintenance.setDescription("Vidange et freins");
        maintenances.save(maintenance);
    }

    private Agence agence(String nom, String ville) {
        Agence a = new Agence();
        a.setNom(nom);
        a.setVille(ville);
        a.setAdresse("Avenue principale, " + ville);
        a.setTelephone("70000000");
        return agences.save(a);
    }

    private Equipement equipement(String libelle) {
        Equipement e = new Equipement();
        e.setLibelle(libelle);
        return equipements.save(e);
    }

    private Vehicule vehicule(String immatriculation, String marque, String modele,
                              CategorieVehicule categorie, String tarif, StatutVehicule statut,
                              Agence agence, List<Equipement> liste) {
        Vehicule v = Vehicule.builder()
                .immatriculation(immatriculation).marque(marque).modele(modele)
                .categorie(categorie).tarifJournalier(new BigDecimal(tarif)).statut(statut)
                .build();
        v.getEquipements().addAll(liste);
        if (agence != null) {
            agence.addVehicule(v);
        }
        return vehicules.save(v);
    }
}
