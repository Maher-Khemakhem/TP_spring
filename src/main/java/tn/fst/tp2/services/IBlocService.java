package tn.fst.tp2.services;

import tn.fst.tp2.entities.Bloc;
import java.util.List;

public interface IBlocService {
    Bloc addBloc(Bloc bloc);
    Bloc updateBloc(Bloc bloc);
    void deleteBloc(long id);
    Bloc getBlocById(long id);
    List<Bloc> getAllBlocs();
    List<Bloc> getBlocsByFoyer(long idFoyer);
    List<Bloc> getBlocsByCapacite(long capacite);
}