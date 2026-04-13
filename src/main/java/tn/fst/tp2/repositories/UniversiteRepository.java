package tn.fst.tp2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fst.tp2.entities.Universite;

public interface UniversiteRepository extends JpaRepository<Universite, Long> {
    Universite findByNomUniversite(String nomUniversite);
}