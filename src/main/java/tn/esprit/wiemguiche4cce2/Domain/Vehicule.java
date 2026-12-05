package tn.esprit.wiemguiche4cce2.Domain;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long idVehicule;
     String immatricule;
     String marque;
     String modele;
     @Enumerated(value = EnumType.STRING)
     CategorieVehicule categorie;
     BigDecimal tarifJournaliser ;
    @Enumerated(value = EnumType.STRING)
    StatutVehicule statut ;
    @ManyToMany
    @JoinTable(
            name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "id_vehicule"),
            inverseJoinColumns = @JoinColumn(name = "id_equipement")
    )
    Set<Equipement> equipements = new HashSet<>();
    @JsonBackReference
    @ManyToOne
    Agence agence;

    /*@ManyToMany (cascade = CascadeType.PERSIST)
    private Set<Equipement> equipements = new HashSet<>();*/
}
