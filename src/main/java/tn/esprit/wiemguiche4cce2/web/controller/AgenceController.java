package tn.esprit.wiemguiche4cce2.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.wiemguiche4cce2.Domain.Agence;
import tn.esprit.wiemguiche4cce2.Services.IAgenceServices;

import java.util.List;

@Tag(name = "Agencewiem", description = "Gestion : agence")
@RestController
@RequiredArgsConstructor
@RequestMapping("/agences")
public class AgenceController {

    private final IAgenceServices iAgenceServices;

    @Operation(summary = "Ajouter une agence")
    @PostMapping("/add")
    public Agence createAgence(@RequestBody Agence agence) {
        return iAgenceServices.addAgence(agence);
    }

    @Operation(summary = "Récupérer une agence par id")
    @GetMapping("/{id}")
    public Agence getAgenceById(@PathVariable Long id) {
        return iAgenceServices.getAgence(id);
    }

    @Operation(summary = "Modifier une agence")
    @PutMapping("/{id}")
    public Agence modifierAgence(@PathVariable Long id, @RequestBody Agence agence) {
        return iAgenceServices.updateAgence(id, agence);
    }

    @Operation(summary = "Supprimer une agence")
    @DeleteMapping("/{id}")
    public void deleteAgence(@PathVariable Long id) {
        iAgenceServices.deleteAgence(id);
    }

    @Operation(summary = "Lister les agences")
    @GetMapping("/all")
    public List<Agence> getAllAgences() {
        return iAgenceServices.getAll();
    }
}