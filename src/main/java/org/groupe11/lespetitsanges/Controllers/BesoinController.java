package org.groupe11.lespetitsanges.Controllers;

import org.groupe11.lespetitsanges.Entites.Besoin;
import org.groupe11.lespetitsanges.Services.BesoinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/besoins")
public class BesoinController {

    @Autowired
    private BesoinService besoinService;

    public BesoinController(BesoinService besoinService) {
        this.besoinService = besoinService;
    }

    @PostMapping
    public ResponseEntity<Besoin> createBesoin(@RequestBody Besoin besoin) {
        return ResponseEntity.ok(besoinService.createBesoin(besoin));
    }

    @GetMapping
    public ResponseEntity<List<Besoin>> getAllBesoins() {
        return ResponseEntity.ok(besoinService.getAllBesoins());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Besoin> getBesoinById(@PathVariable Long id) {
        return ResponseEntity.ok(besoinService.getBesoinById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Besoin> updateBesoin(@PathVariable Long id, @RequestBody Besoin besoin) {
        return ResponseEntity.ok(besoinService.updateBesoin(id, besoin));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBesoin(@PathVariable Long id) {
        besoinService.deleteBesoin(id);
        return ResponseEntity.ok("Besoin supprimé avec succès");
    }
}
