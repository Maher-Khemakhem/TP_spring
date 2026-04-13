package tn.fst.tp2.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.fst.tp2.entities.Universite;
import tn.fst.tp2.repositories.UniversiteRepository;
import tn.fst.tp2.services.IUniversiteService;
import java.util.List;

@Service
@AllArgsConstructor
public class UniversiteServiceImpl implements IUniversiteService {

    private final UniversiteRepository universiteRepository;

    @Override
    public Universite addUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public Universite updateUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public void deleteUniversite(long id) {
        universiteRepository.deleteById(id);
    }

    @Override
    public Universite getUniversiteById(long id) {
        return universiteRepository.findById(id).orElse(null);
    }

    @Override
    public List<Universite> getAllUniversites() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite getUniversiteByNom(String nom) {
        return universiteRepository.findByNomUniversite(nom);
    }
}