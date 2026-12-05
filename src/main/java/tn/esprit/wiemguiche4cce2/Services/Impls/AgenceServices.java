package tn.esprit.wiemguiche4cce2.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.wiemguiche4cce2.Domain.Agence;
import tn.esprit.wiemguiche4cce2.Repository.IAgenceRepository;
import tn.esprit.wiemguiche4cce2.Services.IAgenceServices;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServices implements IAgenceServices {

    private final IAgenceRepository agenceRepository;

    @Override
    public Agence addAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence getAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agence not found"));
    }

    @Override
    public Agence updateAgence(Long id, Agence agence) {
        if (!agenceRepository.existsById(id)) {
            throw new RuntimeException("Agence not found");
        }
        agence.setIdAgence(id);
        return agenceRepository.save(agence);
    }

    @Override
    public void deleteAgence(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new RuntimeException("Agence not found");
        }
        agenceRepository.deleteById(id);
    }

    @Override
    public List<Agence> getAll() {
        return agenceRepository.findAll();
    }
}