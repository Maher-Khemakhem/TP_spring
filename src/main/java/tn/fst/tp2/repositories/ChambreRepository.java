package tn.fst.tp2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.fst.tp2.entities.Chambre;
import tn.fst.tp2.entities.TypeChambre;
import java.util.List;

public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findByTypeC(TypeChambre typeC);
    List<Chambre> findByBlocIdBloc(long idBloc);
    List<Chambre> findByNumeroChambre(long numeroChambre);
}