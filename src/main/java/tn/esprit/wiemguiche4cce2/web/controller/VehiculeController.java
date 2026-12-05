
package tn.esprit.wiemguiche4cce2.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import tn.esprit.wiemguiche4cce2.Domain.CategorieVehicule;
import tn.esprit.wiemguiche4cce2.Domain.Vehicule;
import tn.esprit.wiemguiche4cce2.Services.IVehiculeServices;
import tn.esprit.wiemguiche4cce2.web.controller.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;


@Tag(name = "Vehiculewiem", description = "Gestion : vehicule")
@RestController
@RequiredArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {

    private final IVehiculeServices iVehiculeServices;

    @Operation(summary = "Lister : vehicules")
    @PostMapping("/add")
    public Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return iVehiculeServices.addVehicule(vehicule);
    }

    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return iVehiculeServices.getVehicule(id);
    }

    @PutMapping("/{id}")
    public Vehicule modifierVehicule(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return iVehiculeServices.updateVehicule(id, vehicule);
    }

    @DeleteMapping("/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        iVehiculeServices.deleteVehicule(id);
    }

    @GetMapping("/all")
    public List<Vehicule> getAllVehicules() {
        return iVehiculeServices.getAll();
    }

    @PutMapping("/assign/{idVehicule}/{idAgence}")
    public Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.assignToAgence(idVehicule, idAgence);
    }

    @PutMapping("/unassignToAgence/{idVehicule}/{idAgence}")
    public Vehicule unassignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.unassignToAgence(idVehicule, idAgence);
    }

    @PutMapping("/assignEquipement/{idVehicule}/{idEquipement}")
    public Vehicule assignToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeServices.assignToEquipements(idVehicule, idEquipement);
    }
    @PostMapping("/addAndAssignToAgence/{idAgence}")
    public Vehicule addVehiculeAndAssignToAgence(@RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.addvehiculeAndAssignToAgence(vehicule, idAgence);
    }

    @PutMapping("/unassignEquipement/{idVehicule}/{idEquipement}")
    public Vehicule unassignToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeServices.unassignToEquipements(idVehicule, idEquipement);
    }

    @GetMapping("/getDto/{id}")
    public VehiculeDTO getVehiculeDto(@PathVariable Long id) {
        return iVehiculeServices.toDto(iVehiculeServices.getVehicule(id));
    }




    @GetMapping("/getByCategorie/{categorie}")
    public List<Vehicule> afficherVehiculesParCategorie(@PathVariable CategorieVehicule categorie) {
        return iVehiculeServices.afficherVehiculesParCategorie(categorie);
    }

    @GetMapping("/getByCategorieAndTarification/{categorie}/{min}/{max}")
    public List<Vehicule> afficherVehiculeParCategorieEtTarification(
            @PathVariable CategorieVehicule categorie,
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max
    ) {
        return iVehiculeServices.afficherVehiculeParCategorieEtTarification(categorie, min, max);
    }
}
