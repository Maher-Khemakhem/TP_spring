package tn.fst.tp2.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.fst.tp2.entities.Reservation;
import tn.fst.tp2.services.IReservationService;
import java.util.List;

@RestController
@RequestMapping("/reservation")
@AllArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @PostMapping("/add")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @PutMapping("/update")
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteReservation(@PathVariable String id) {
        reservationService.deleteReservation(id);
    }

    @GetMapping("/get/{id}")
    public Reservation getReservationById(@PathVariable String id) {
        return reservationService.getReservationById(id);
    }

    @GetMapping("/all")
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @GetMapping("/valides/{estValide}")
    public List<Reservation> getReservationsValides(@PathVariable boolean estValide) {
        return reservationService.getReservationsValides(estValide);
    }

    @GetMapping("/byChambre/{idChambre}")
    public List<Reservation> getReservationsByChambre(@PathVariable long idChambre) {
        return reservationService.getReservationsByChambre(idChambre);
    }
}