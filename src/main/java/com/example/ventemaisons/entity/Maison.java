package com.example.ventemaisons.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Data;

@Entity
@Table(name = "maisons")
@Data
public class Maison {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private Double prix;
    private String adresse;
    private Double surface;
    private Integer nbChambres;
    private String description;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "proprietaire_id")
    private Proprietaire proprietaire;

}