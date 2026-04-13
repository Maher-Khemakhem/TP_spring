package tn.fst.tp2.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.fst.tp2.entities.Etudiant;
import tn.fst.tp2.repositories.EtudiantRepository;
import tn.fst.tp2.services.IEtudiantService;
import java.util.List;

@Service
@AllArgsConstructor
public class EtudiantServiceImpl implements IEtudiantService {

    private final EtudiantRepository etudiantRepository;

    @Override
    public Etudiant addEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void deleteEtudiant(long id) {
        etudiantRepository.deleteById(id);
    }

    @Override
    public Etudiant getEtudiantById(long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    @Override
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant getEtudiantByCin(long cin) {
        return etudiantRepository.findByCin(cin);
    }

    @Override
    public List<Etudiant> getEtudiantsByEcole(String ecole) {
        return etudiantRepository.findByEcole(ecole);
    }
}