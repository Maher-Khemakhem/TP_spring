package tn.fst.tp2.services;

import tn.fst.tp2.entities.Etudiant;
import java.util.List;

public interface IEtudiantService {
    Etudiant addEtudiant(Etudiant etudiant);
    Etudiant updateEtudiant(Etudiant etudiant);
    void deleteEtudiant(long id);
    Etudiant getEtudiantById(long id);
    List<Etudiant> getAllEtudiants();
    Etudiant getEtudiantByCin(long cin);
    List<Etudiant> getEtudiantsByEcole(String ecole);
}