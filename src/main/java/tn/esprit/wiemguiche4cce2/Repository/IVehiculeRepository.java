package tn.esprit.wiemguiche4cce2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.wiemguiche4cce2.Domain.CategorieVehicule;
import tn.esprit.wiemguiche4cce2.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByCategorie(CategorieVehicule categorieVehicule);

    List<Vehicule> findByCategorieAndTarifJournaliserBetween(
            CategorieVehicule categorie,
            BigDecimal min,
            BigDecimal max
    );

}
