package com.example.ventemaisons.controller;

import com.example.ventemaisons.entity.Proprietaire;
import com.example.ventemaisons.service.ProprietaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/proprietaires")
@CrossOrigin(origins = "*")
public class ProprietaireController {

    @Autowired
    private ProprietaireService proprietaireService;

    @GetMapping
    public List<Proprietaire> getAll() {
        return proprietaireService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proprietaire> getById(@PathVariable Long id) {
        return proprietaireService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Proprietaire> create(@RequestBody Proprietaire proprietaire) {
        try {
            Proprietaire saved = proprietaireService.save(proprietaire);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Proprietaire> update(
            @PathVariable Long id,
            @RequestBody Proprietaire proprietaire) {
        try {
            Proprietaire updated = proprietaireService.update(id, proprietaire);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        proprietaireService.delete(id);
        return ResponseEntity.noContent().build();
    }
}