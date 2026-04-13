package tn.fst.tp2.services;

import tn.fst.tp2.entities.Foyer;
import java.util.List;

public interface IFoyerService {
    Foyer addFoyer(Foyer foyer);
    Foyer updateFoyer(Foyer foyer);
    void deleteFoyer(long id);
    Foyer getFoyerById(long id);
    List<Foyer> getAllFoyers();
    Foyer getFoyerByNom(String nom);
}