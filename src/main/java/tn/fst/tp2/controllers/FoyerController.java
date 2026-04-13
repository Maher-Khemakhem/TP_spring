package tn.fst.tp2.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.fst.tp2.entities.Foyer;
import tn.fst.tp2.services.IFoyerService;
import java.util.List;

@RestController
@RequestMapping("/foyer")
@AllArgsConstructor
public class FoyerController {

    private final IFoyerService foyerService;

    @PostMapping("/add")
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    @PutMapping("/update")
    public Foyer updateFoyer(@RequestBody Foyer foyer) {
        return foyerService.updateFoyer(foyer);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteFoyer(@PathVariable long id) {
        foyerService.deleteFoyer(id);
    }

    @GetMapping("/get/{id}")
    public Foyer getFoyerById(@PathVariable long id) {
        return foyerService.getFoyerById(id);
    }

    @GetMapping("/all")
    public List<Foyer> getAllFoyers() {
        return foyerService.getAllFoyers();
    }

    @GetMapping("/byNom/{nom}")
    public Foyer getFoyerByNom(@PathVariable String nom) {
        return foyerService.getFoyerByNom(nom);
    }
}