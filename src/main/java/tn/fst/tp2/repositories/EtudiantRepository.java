package tn.fst.tp2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fst.tp2.entities.Etudiant;
import java.util.List;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Etudiant findByCin(long cin);
    List<Etudiant> findByNomEt(String nomEt);
    List<Etudiant> findByEcole(String ecole);
}