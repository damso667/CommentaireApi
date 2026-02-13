package com.example.PremiereApplication.model;

import com.example.PremiereApplication.Enums.TypeSentiment;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;

@Entity
@Table(name = "commentaire")
public class commentaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String texte;
    @Enumerated(EnumType.STRING)
    private TypeSentiment typeCommentaire;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "id_client")
    private client client;

    public commentaire() {
    }

    public commentaire(long id, String texte, TypeSentiment typeCommentaire, client client) {
        this.id = id;
        this.texte = texte;
        this.typeCommentaire = typeCommentaire;
        this.client = client;
    }
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTexte() {
        return texte;
    }

    public void setTexte(String texte) {
        this.texte = texte;
    }

    public TypeSentiment getTypeCommentaire() {
        return typeCommentaire;
    }

    public void setTypeCommentaire(TypeSentiment typeCommentaire) {
        this.typeCommentaire = typeCommentaire;
    }

    public client getClient() {
        return client;
    }

    public void setClient(client client) {
        this.client = client;
    }

    


}
