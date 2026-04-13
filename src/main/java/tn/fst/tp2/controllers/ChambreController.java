package tn.fst.tp2.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.fst.tp2.entities.Chambre;
import tn.fst.tp2.entities.TypeChambre;
import tn.fst.tp2.services.IChambreService;
import java.util.List;

@RestController
@RequestMapping("/chambre")
@AllArgsConstructor
public class ChambreController {

    private final IChambreService chambreService;

    @PostMapping("/add")
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    @PutMapping("/update")
    public Chambre updateChambre(@RequestBody Chambre chambre) {
        return chambreService.updateChambre(chambre);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteChambre(@PathVariable long id) {
        chambreService.deleteChambre(id);
    }

    @GetMapping("/get/{id}")
    public Chambre getChambreById(@PathVariable long id) {
        return chambreService.getChambreById(id);
    }

    @GetMapping("/all")
    public List<Chambre> getAllChambres() {
        return chambreService.getAllChambres();
    }

    @GetMapping("/byType/{type}")
    public List<Chambre> getChambresByType(@PathVariable TypeChambre type) {
        return chambreService.getChambresByType(type);
    }

    @GetMapping("/byBloc/{idBloc}")
    public List<Chambre> getChambresByBloc(@PathVariable long idBloc) {
        return chambreService.getChambresByBloc(idBloc);
    }
}