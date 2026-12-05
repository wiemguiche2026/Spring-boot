package tn.esprit.wiemguiche4cce2.web.controller.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeDTO {
    @NotNull(message = "La marque ne peut pas être nulle")
    private String marque;

    private String modele;

    @NotNull(message ="le champs immatricule est obligatoire")
    private String immatricule;

    @NotNull(message = "tarif obligatoire")
    @Positive(message = "le tarif doit etre positif")
    private BigDecimal tarif;

    private String nomAgence;
}
