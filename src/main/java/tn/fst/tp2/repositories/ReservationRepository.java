package tn.fst.tp2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fst.tp2.entities.Reservation;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, String> {
    List<Reservation> findByEstValide(boolean estValide);
    List<Reservation> findByChambreIdChambre(long idChambre);
}