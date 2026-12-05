package tn.esprit.wiemguiche4cce2.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.wiemguiche4cce2.Domain.Agence;
import tn.esprit.wiemguiche4cce2.Domain.CategorieVehicule;
import tn.esprit.wiemguiche4cce2.Domain.Equipement;
import tn.esprit.wiemguiche4cce2.Domain.Vehicule;
import tn.esprit.wiemguiche4cce2.Repository.IAgenceRepository;
import tn.esprit.wiemguiche4cce2.Repository.IEquipementRepository;
import tn.esprit.wiemguiche4cce2.Services.IVehiculeServices;
import tn.esprit.wiemguiche4cce2.Repository.IVehiculeRepository;
import tn.esprit.wiemguiche4cce2.web.controller.dto.VehiculeDTO;
import tn.esprit.wiemguiche4cce2.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeServices implements IVehiculeServices {
    private final IVehiculeRepository iVehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementRepository iEquipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Transactional(readOnly = true)
    @Override
    public Vehicule getVehicule(Long id) {
        return iVehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule not found with id " + id));
    }

    @Override
    public Vehicule updateVehicule(Long id, Vehicule vehicule) {
        getVehicule(id);
        vehicule.setIdVehicule(id);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        if (!iVehiculeRepository.existsById(id)) {
            throw new EntityNotFoundException("Vehicule not found with id " + id);
        }
        iVehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAll() {
        return iVehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehicule(idVehicule);
        Agence agence = iAgenceRepository.findById(idAgence).orElseThrow(() -> new EntityNotFoundException("Agence not found"));
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignToEquipements(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehicule(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement not found with id " + idEquipement));
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new HashSet<>());
        }
        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignToEquipements(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehicule(idVehicule);
        iEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement not found with id " + idEquipement));
        if (vehicule.getEquipements() == null
                || !vehicule.getEquipements().removeIf(e -> e.getIdEquipement() == idEquipement)) {
            throw new IllegalStateException("Equipement is not assigned to this vehicule");
        }
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehicule(idVehicule);
        iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence not found with id " + idAgence));
        if (vehicule.getAgence() == null || !idAgence.equals(vehicule.getAgence().getIdAgence())) {
            throw new IllegalStateException("Vehicule is not assigned to this agence");
        }
        vehicule.setAgence(null);
        return iVehiculeRepository.save(vehicule);
    }

    @Transactional
    public Vehicule addvehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence not found with id "+ idAgence));
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public VehiculeDTO toDto(Vehicule vehicule) {
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public List<Vehicule> afficherVehiculesParCategorie(CategorieVehicule categorie) {
        return iVehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> afficherVehiculeParCategorieEtTarification(
            CategorieVehicule categorie,
            BigDecimal min,
            BigDecimal max
    ) {
        return iVehiculeRepository.findByCategorieAndTarifJournaliserBetween(categorie, min, max);
    }
/*chaque 1 min aff alert
    @Scheduled(fixedRate = 60000)
    @Override
    public void alert(){
        log.info("ALERT");
    }*/
    /*
    @Scheduled(fixedDelay = 60000)
    @Override
    public void alert(){
        log.info("ALERT");
    }*/
//planifier les taches avec cron expression
    @Scheduled(cron = "0 0 8 2 * MON") // chaque lundi du mois à 8h du matin
    @Override
    public void alert(){
        log.info("ALERT");
    }

}
