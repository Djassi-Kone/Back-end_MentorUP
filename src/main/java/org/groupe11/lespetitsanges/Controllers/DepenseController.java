package org.groupe11.lespetitsanges.Controllers;

import org.groupe11.lespetitsanges.Entites.Depense;
import org.groupe11.lespetitsanges.Services.DepenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/depenses")
public class DepenseController {

    private final DepenseService depenseService;

    public DepenseController(DepenseService depenseService) {
        this.depenseService = depenseService;
    }

    @PostMapping("/create-depense")
    public ResponseEntity<Depense> createDepense(@RequestBody Depense depense) {
        return ResponseEntity.ok(depenseService.createDepense(depense));
    }

    @GetMapping
    public ResponseEntity<List<Depense>> getAllDepenses() {
        return ResponseEntity.ok(depenseService.getAllDepenses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Depense> getDepenseById(@PathVariable Long id) {
        return ResponseEntity.ok(depenseService.getDepenseById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Depense> updateDepense(@PathVariable Long id, @RequestBody Depense depense) {
        return ResponseEntity.ok(depenseService.updateDepense(id, depense));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepense(@PathVariable Long id) {
        depenseService.deleteDepense(id);
        return ResponseEntity.ok("Dépense supprimée avec succès");
    }
}
