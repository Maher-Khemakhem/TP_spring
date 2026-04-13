package tn.fst.tp2.services;

import tn.fst.tp2.entities.Reservation;
import java.util.List;

public interface IReservationService {
    Reservation addReservation(Reservation reservation);
    Reservation updateReservation(Reservation reservation);
    void deleteReservation(String id);
    Reservation getReservationById(String id);
    List<Reservation> getAllReservations();
    List<Reservation> getReservationsValides(boolean estValide);
    List<Reservation> getReservationsByChambre(long idChambre);
}