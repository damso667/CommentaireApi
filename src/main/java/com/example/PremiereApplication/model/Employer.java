package com.example.PremiereApplication.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity
public class Employer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nom;
    private String email;
    private String lieu_residance;
    private String mot_de_passe;

    @Lob
    private byte[] data;

    // public Employer(String nom, String email, String lieu_residance, String mot_de_passe, String name, byte[] data) {
    //     this.nom = nom;
    //     this.email = email;
    //     this.lieu_residance = lieu_residance;
    //     this.mot_de_passe = mot_de_passe;
    //     this.name = name;
    //     this.data = data;
    // }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLieu_residance() {
        return lieu_residance;
    }

    public void setLieu_residance(String lieu_residance) {
        this.lieu_residance = lieu_residance;
    }

    public String getMot_de_passe() {
        return mot_de_passe;
    }

    public void setMot_de_passe(String mot_de_passe) {
        this.mot_de_passe = mot_de_passe;
    }



    public byte[] getData() {
        return data;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

    

    
    
}
