package tn.fst.tp2.services;

import tn.fst.tp2.entities.Universite;
import java.util.List;

public interface IUniversiteService {
    Universite addUniversite(Universite universite);
    Universite updateUniversite(Universite universite);
    void deleteUniversite(long id);
    Universite getUniversiteById(long id);
    List<Universite> getAllUniversites();
    Universite getUniversiteByNom(String nom);
}