package tn.esprit.wiemguiche4cce2.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.wiemguiche4cce2.Domain.Reservation;
import tn.esprit.wiemguiche4cce2.Services.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reservations")
public class ReservationController {
    private final IReservationService reservationService;

    @GetMapping("/getbydate/{date}")
    public List<Reservation> getReservationByDate(@PathVariable LocalDate date) {
        return reservationService.afficherReservationDate(date);
    }
}
