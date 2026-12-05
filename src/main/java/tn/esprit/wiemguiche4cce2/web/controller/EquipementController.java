package tn.esprit.wiemguiche4cce2.web.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.wiemguiche4cce2.Domain.Equipement;
import tn.esprit.wiemguiche4cce2.Services.IEquipementService;

import java.util.List;

@Tag(name = "Equipementwiem", description = "Gestion Equipements")
@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipementService iEquipementService;

    @Operation(summary = "Ajouter Equipement")
    @PostMapping
    public Equipement createEquipement(@RequestBody Equipement equipement) {
        return iEquipementService.addEquipement(equipement);
    }

    @Operation(summary = "Afficher un Equipement")
    @GetMapping("/{id}")
    public Equipement getEquipement(@PathVariable Long id) {
        return iEquipementService.getEquipement(id);
    }

    @Operation(summary = "Modifier Equipement")
    @PutMapping("/{id}")
    public void modifyEquipement(@PathVariable Long id, @RequestBody Equipement equipement) {
        iEquipementService.updateEquipement(id, equipement);
    }

    @Operation(summary = "Supprimer Equipement")
    @DeleteMapping("/{id}")
    public void deleteEquipement(@PathVariable Long id) {
        iEquipementService.deleteEquipement(id);
    }

    @Operation(summary = "Afficher tous les Equipements")
    @GetMapping
    public List<Equipement> getAllEquipements() {
        return iEquipementService.getAllEquipements();
    }
}