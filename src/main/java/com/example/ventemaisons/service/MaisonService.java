package com.example.ventemaisons.service;

import com.example.ventemaisons.entity.Maison;
import com.example.ventemaisons.repository.MaisonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MaisonService {

    @Autowired
    private MaisonRepository maisonRepository;

    public List<Maison> getAllWithProprietaire() {
        return maisonRepository.findAllWithProprietaire();
    }

    public List<Maison> getAll() {
        return maisonRepository.findAll();
    }

    public Optional<Maison> getById(Long id) {
        return maisonRepository.findById(id);
    }

    public Maison save(Maison maison) {
        return maisonRepository.save(maison);
    }

    public Maison update(Long id, Maison maison) {
        maison.setId(id);
        return maisonRepository.save(maison);
    }

    public void delete(Long id) {
        maisonRepository.deleteById(id);
    }

    public List<Maison> getByProprietaire(Long propId) {
        return maisonRepository.findByProprietaireId(propId);
    }
}