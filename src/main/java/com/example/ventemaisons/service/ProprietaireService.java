package com.example.ventemaisons.service;

import com.example.ventemaisons.entity.Proprietaire;
import com.example.ventemaisons.repository.ProprietaireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProprietaireService {

    @Autowired
    private ProprietaireRepository proprietaireRepository;

    public List<Proprietaire> getAll() {
        return proprietaireRepository.findAll();
    }

    public Optional<Proprietaire> getById(Long id) {
        return proprietaireRepository.findById(id);
    }

    public Proprietaire save(Proprietaire proprietaire) {
        return proprietaireRepository.save(proprietaire);
    }

    public Proprietaire update(Long id, Proprietaire proprietaire) {
        proprietaire.setId(id);
        return proprietaireRepository.save(proprietaire);
    }

    public void delete(Long id) {
        proprietaireRepository.deleteById(id);
    }
}