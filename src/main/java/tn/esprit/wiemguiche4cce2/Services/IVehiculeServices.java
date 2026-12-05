package tn.esprit.wiemguiche4cce2.Services;

import tn.esprit.wiemguiche4cce2.Domain.CategorieVehicule;
import tn.esprit.wiemguiche4cce2.Domain.Vehicule;
import tn.esprit.wiemguiche4cce2.web.controller.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeServices {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule getVehicule(Long id);
    Vehicule updateVehicule(Long id, Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAll();
    Vehicule assignToAgence(Long idVehicule, Long idAgence);
    Vehicule unassignToAgence(Long idVehicule, Long idAgence);
    Vehicule assignToEquipements(Long idVehicule, Long idEquipement);
    Vehicule unassignToEquipements(Long idVehicule, Long idEquipement);
    Vehicule addvehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence);
    VehiculeDTO toDto(Vehicule vehicule);
    List<Vehicule> afficherVehiculesParCategorie(CategorieVehicule categorie);
    List<Vehicule> afficherVehiculeParCategorieEtTarification(
            CategorieVehicule categorie,
            BigDecimal min,
            BigDecimal max
    );

    void alert();
}