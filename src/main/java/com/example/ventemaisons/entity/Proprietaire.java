package com.example.ventemaisons.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "proprietaires")
@Data
public class Proprietaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    
    @JsonIgnore 
    @OneToMany(mappedBy = "proprietaire", 
    cascade = CascadeType.ALL,
    fetch = FetchType.LAZY)
    private List<Maison> maisons;
    
}