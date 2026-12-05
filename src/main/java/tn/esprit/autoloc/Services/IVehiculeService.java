package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.web.dto.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    // K1 véhicules d'une marque
    List<VehiculeResumeDTO> findByMarque(String marque);
    // K2 catégorie et statut
    List<VehiculeResumeDTO> findByCategorieEtStatut(CategorieVehicule categorie, StatutVehicule statut);
    // K3 tarif entre min et max
    List<VehiculeResumeDTO> findByTarif(BigDecimal min, BigDecimal max);
    // K4 modèle contenant un mot-clé
    List<VehiculeResumeDTO> findByModele(String motCle);
    // K5 liste de catégories
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    // K6 immatriculation existante
    boolean existeImmatriculation(String immatriculation);
    // K7 nombre par statut
    long compterParStatut(StatutVehicule statut);
    // K8 les 3 moins chers
    List<VehiculeResumeDTO> findMoinsChers();
    // K9 véhicules d'une agence
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    // K10 véhicules sans agence
    List<VehiculeResumeDTO> findSansAgence();
    // J1 par ville
    List<VehiculeResumeDTO> findByVille(String ville);
    // J2 par équipement
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    // J3 au moins N équipements
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    // J4 réservés par un client
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    // J5 jamais réservés
    List<VehiculeResumeDTO> findJamaisReserves();
    // J6 en maintenance à une date
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);

    // J7
    VehiculeResponseDTO findDetails(Long id);

    // J8
    List<NbVehiculesAgenceDTO> compterParAgence();
}
