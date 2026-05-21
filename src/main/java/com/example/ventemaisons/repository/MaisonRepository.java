package com.example.ventemaisons.repository;

import com.example.ventemaisons.entity.Maison;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface MaisonRepository extends JpaRepository<Maison, Long> {

    List<Maison> findByProprietaireId(Long proprietaireId);

    // Charge le proprietaire en même temps
    @Query("SELECT m FROM Maison m LEFT JOIN FETCH m.proprietaire")
    List<Maison> findAllWithProprietaire();
}