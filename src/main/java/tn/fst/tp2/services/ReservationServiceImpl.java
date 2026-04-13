package tn.fst.tp2.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.fst.tp2.entities.Reservation;
import tn.fst.tp2.repositories.ReservationRepository;
import tn.fst.tp2.services.IReservationService;
import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(String id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public Reservation getReservationById(String id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public List<Reservation> getReservationsValides(boolean estValide) {
        return reservationRepository.findByEstValide(estValide);
    }

    @Override
    public List<Reservation> getReservationsByChambre(long idChambre) {
        return reservationRepository.findByChambreIdChambre(idChambre);
    }
}