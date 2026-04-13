package tn.fst.tp2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fst.tp2.entities.Foyer;
import java.util.List;

public interface FoyerRepository extends JpaRepository<Foyer, Long> {
    Foyer findByNomFoyer(String nomFoyer);
    List<Foyer> findByCapaciteFoyerGreaterThan(long capacite);
}