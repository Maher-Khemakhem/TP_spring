package tn.fst.tp2.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.fst.tp2.entities.Bloc;
import tn.fst.tp2.repositories.BlocRepository;
import tn.fst.tp2.services.IBlocService;
import java.util.List;

@Service
@AllArgsConstructor
public class BlocServiceImpl implements IBlocService {

    private final BlocRepository blocRepository;

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public void deleteBloc(long id) {
        blocRepository.deleteById(id);
    }

    @Override
    public Bloc getBlocById(long id) {
        return blocRepository.findById(id).orElse(null);
    }

    @Override
    public List<Bloc> getAllBlocs() {
        return blocRepository.findAll();
    }

    @Override
    public List<Bloc> getBlocsByFoyer(long idFoyer) {
        return blocRepository.findByFoyerIdFoyer(idFoyer);
    }

    @Override
    public List<Bloc> getBlocsByCapacite(long capacite) {
        return blocRepository.findByCapaciteBlocGreaterThan(capacite);
    }
}