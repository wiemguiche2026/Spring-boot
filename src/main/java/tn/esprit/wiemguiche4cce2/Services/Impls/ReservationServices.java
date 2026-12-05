package tn.esprit.wiemguiche4cce2.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.wiemguiche4cce2.Domain.Reservation;
import tn.esprit.wiemguiche4cce2.Repository.IReservationRepository;
import tn.esprit.wiemguiche4cce2.Services.IReservationService;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServices implements IReservationService {
    private final IReservationRepository reservationRepository;

    @Override
    public List<Reservation> findByClient_Email(String email) {
        return reservationRepository.findByClient_Email(email);
    }

    @Override
    public List<Reservation> afficherReservationDate(LocalDate date) {
        return reservationRepository.afficherReservationParDate(date);
    }
}
