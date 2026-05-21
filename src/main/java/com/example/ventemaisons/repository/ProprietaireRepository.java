package com.example.ventemaisons.repository;

import com.example.ventemaisons.entity.Proprietaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProprietaireRepository extends JpaRepository<Proprietaire, Long> {
}