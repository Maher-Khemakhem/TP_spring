package tn.fst.tp2.services;

import tn.fst.tp2.entities.Chambre;
import tn.fst.tp2.entities.TypeChambre;
import java.util.List;

public interface IChambreService {
    Chambre addChambre(Chambre chambre);
    Chambre updateChambre(Chambre chambre);
    void deleteChambre(long id);
    Chambre getChambreById(long id);
    List<Chambre> getAllChambres();
    List<Chambre> getChambresByType(TypeChambre type);
    List<Chambre> getChambresByBloc(long idBloc);
}