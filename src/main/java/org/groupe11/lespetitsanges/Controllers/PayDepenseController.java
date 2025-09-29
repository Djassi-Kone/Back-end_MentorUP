package org.groupe11.lespetitsanges.Controllers;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.Entites.PayDepense;
import org.groupe11.lespetitsanges.Repository.PayDepenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pay-depenses")
@RequiredArgsConstructor
public class PayDepenseController {

    @Autowired
    private PayDepenseRepository repository;

    @GetMapping
    public ResponseEntity<List<PayDepense>> findAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PayDepense> findById(@PathVariable Long id) {
        return ResponseEntity.of(repository.findById(id));
    }
}
