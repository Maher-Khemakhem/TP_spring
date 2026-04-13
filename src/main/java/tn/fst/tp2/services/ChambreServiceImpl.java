package tn.fst.tp2.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.fst.tp2.entities.Chambre;
import tn.fst.tp2.entities.TypeChambre;
import tn.fst.tp2.repositories.ChambreRepository;
import tn.fst.tp2.services.IChambreService;
import java.util.List;

@Service
@AllArgsConstructor
public class ChambreServiceImpl implements IChambreService {

    private final ChambreRepository chambreRepository;

    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(long id) {
        chambreRepository.deleteById(id);
    }

    @Override
    public Chambre getChambreById(long id) {
        return chambreRepository.findById(id).orElse(null);
    }

    @Override
    public List<Chambre> getAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public List<Chambre> getChambresByType(TypeChambre type) {
        return chambreRepository.findByTypeC(type);
    }

    @Override
    public List<Chambre> getChambresByBloc(long idBloc) {
        return chambreRepository.findByBlocIdBloc(idBloc);
    }
}