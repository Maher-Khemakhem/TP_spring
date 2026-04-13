package tn.fst.tp2.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.fst.tp2.entities.Etudiant;
import tn.fst.tp2.services.IEtudiantService;
import java.util.List;

@RestController
@RequestMapping("/etudiant")
@AllArgsConstructor
public class EtudiantController {

    private final IEtudiantService etudiantService;

    @PostMapping("/add")
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.addEtudiant(etudiant);
    }

    @PutMapping("/update")
    public Etudiant updateEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(etudiant);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEtudiant(@PathVariable long id) {
        etudiantService.deleteEtudiant(id);
    }

    @GetMapping("/get/{id}")
    public Etudiant getEtudiantById(@PathVariable long id) {
        return etudiantService.getEtudiantById(id);
    }

    @GetMapping("/all")
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.getAllEtudiants();
    }

    @GetMapping("/byCin/{cin}")
    public Etudiant getEtudiantByCin(@PathVariable long cin) {
        return etudiantService.getEtudiantByCin(cin);
    }

    @GetMapping("/byEcole/{ecole}")
    public List<Etudiant> getEtudiantsByEcole(@PathVariable String ecole) {
        return etudiantService.getEtudiantsByEcole(ecole);
    }
}