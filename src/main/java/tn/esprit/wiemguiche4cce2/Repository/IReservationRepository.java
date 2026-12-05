package tn.esprit.wiemguiche4cce2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.wiemguiche4cce2.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClient_Email(String email);

    @Query("SELECT r FROM Reservation r WHERE r.dateDebut < :date")
    List<Reservation> afficherReservationParDate(@Param("date") LocalDate date);
}
