package tn.fst.tp2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fst.tp2.entities.Bloc;
import java.util.List;

public interface BlocRepository extends JpaRepository<Bloc, Long> {
    List<Bloc> findByNomBloc(String nomBloc);
    List<Bloc> findByFoyerIdFoyer(long idFoyer);
    List<Bloc> findByCapaciteBlocGreaterThan(long capacite);
}