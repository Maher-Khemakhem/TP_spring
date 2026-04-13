package tn.fst.tp2.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.fst.tp2.entities.Bloc;
import tn.fst.tp2.services.IBlocService;
import java.util.List;

@RestController
@RequestMapping("/bloc")
@AllArgsConstructor
public class BlocController {

    private final IBlocService blocService;

    @PostMapping("/add")
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.addBloc(bloc);
    }

    @PutMapping("/update")
    public Bloc updateBloc(@RequestBody Bloc bloc) {
        return blocService.updateBloc(bloc);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteBloc(@PathVariable long id) {
        blocService.deleteBloc(id);
    }

    @GetMapping("/get/{id}")
    public Bloc getBlocById(@PathVariable long id) {
        return blocService.getBlocById(id);
    }

    @GetMapping("/all")
    public List<Bloc> getAllBlocs() {
        return blocService.getAllBlocs();
    }

    @GetMapping("/byFoyer/{idFoyer}")
    public List<Bloc> getBlocsByFoyer(@PathVariable long idFoyer) {
        return blocService.getBlocsByFoyer(idFoyer);
    }

    @GetMapping("/byCapacite/{capacite}")
    public List<Bloc> getBlocsByCapacite(@PathVariable long capacite) {
        return blocService.getBlocsByCapacite(capacite);
    }
}