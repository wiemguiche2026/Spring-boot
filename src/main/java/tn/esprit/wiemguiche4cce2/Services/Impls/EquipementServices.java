package tn.esprit.wiemguiche4cce2.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.wiemguiche4cce2.Domain.Equipement;
import tn.esprit.wiemguiche4cce2.Repository.IEquipementRepository;
import tn.esprit.wiemguiche4cce2.Services.IEquipementService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServices implements IEquipementService {

    private final IEquipementRepository iEquipementRepository;

    @Override
    public Equipement addEquipement(Equipement equipement) {
        return iEquipementRepository.save(equipement);
    }

    @Override
    public void updateEquipement(Long idEquipement, Equipement equipement) {
        getEquipement(idEquipement);
        equipement.setIdEquipement(idEquipement);
        iEquipementRepository.save(equipement);
    }

    @Override
    public Equipement getEquipement(Long id) {
        return iEquipementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Equipement not found with id " + id));
    }

    @Override
    public void deleteEquipement(Long id) {
        iEquipementRepository.deleteById(id);
    }

    @Override
    public List<Equipement> getAllEquipements() {
        return iEquipementRepository.findAll();
    }
}