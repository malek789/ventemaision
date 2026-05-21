package com.example.ventemaisons.controller;

import com.example.ventemaisons.entity.Maison;
import com.example.ventemaisons.entity.Proprietaire;
import com.example.ventemaisons.repository.ProprietaireRepository;
import com.example.ventemaisons.service.MaisonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/maisons")
@CrossOrigin(origins = "*")
public class MaisonController {

	 @Autowired
	 private MaisonService maisonService;

	 @Autowired
	  private ProprietaireRepository proprietaireRepository;

    @GetMapping
    public List<Maison> getAll() {
        return maisonService.getAllWithProprietaire();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Maison> getById(@PathVariable Long id) {
        return maisonService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    

    @PostMapping
    public ResponseEntity<Maison> create(@RequestBody Maison maison) {
        // Charge le vrai proprietaire depuis la BD
        if (maison.getProprietaire() != null && maison.getProprietaire().getId() != null) {
            Proprietaire prop = proprietaireRepository
                .findById(maison.getProprietaire().getId())
                .orElse(null);
            maison.setProprietaire(prop);
        }
        Maison saved = maisonService.save(maison);
        return ResponseEntity.ok(saved);
    }
    @PutMapping("/{id}")
    public Maison update(@PathVariable Long id, @RequestBody Maison maison) {
        return maisonService.update(id, maison);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        maisonService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/proprietaire/{propId}")
    public List<Maison> getByProprietaire(@PathVariable Long propId) {
        return maisonService.getByProprietaire(propId);
    }
}