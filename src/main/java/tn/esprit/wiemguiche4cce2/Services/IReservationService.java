package tn.esprit.wiemguiche4cce2.Services;

import tn.esprit.wiemguiche4cce2.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    List<Reservation> findByClient_Email(String email);

    List<Reservation> afficherReservationDate(LocalDate date);
}
