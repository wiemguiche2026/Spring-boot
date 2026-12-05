package tn.esprit.wiemguiche4cce2.Services;

import tn.esprit.wiemguiche4cce2.Domain.Equipement;

import java.util.List;

public interface IEquipementService {
    Equipement addEquipement(Equipement equipement);
    Equipement getEquipement(Long id);
    void updateEquipement(Long idEquipement, Equipement equipement);
    void deleteEquipement(Long id);
    List<Equipement> getAllEquipements();
}
