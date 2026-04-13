package tn.fst.tp2.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.fst.tp2.entities.Universite;
import tn.fst.tp2.services.IUniversiteService;
import java.util.List;

@RestController
@RequestMapping("/universite")
@AllArgsConstructor
public class UniversiteController {

    private final IUniversiteService universiteService;

    @PostMapping("/add")
    public Universite addUniversite(@RequestBody Universite universite) {
        return universiteService.addUniversite(universite);
    }

    @PutMapping("/update")
    public Universite updateUniversite(@RequestBody Universite universite) {
        return universiteService.updateUniversite(universite);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUniversite(@PathVariable long id) {
        universiteService.deleteUniversite(id);
    }

    @GetMapping("/get/{id}")
    public Universite getUniversiteById(@PathVariable long id) {
        return universiteService.getUniversiteById(id);
    }

    @GetMapping("/all")
    public List<Universite> getAllUniversites() {
        return universiteService.getAllUniversites();
    }

    @GetMapping("/byNom/{nom}")
    public Universite getUniversiteByNom(@PathVariable String nom) {
        return universiteService.getUniversiteByNom(nom);
    }
}