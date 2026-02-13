package com.example.PremiereApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.PremiereApplication.Enums.TypeSentiment;
import com.example.PremiereApplication.model.client;
import com.example.PremiereApplication.model.commentaire;
import com.example.PremiereApplication.repository.repositoryCommentaire;

@Service
public class ServiceCommentaire {
    private final ServiceClientCom serviceClientCom;
    private final repositoryCommentaire repositoryCommentaire;


    // Permet de creer le commentaire et le sentiment en meme temps celon certaine condition
    public ServiceCommentaire(ServiceClientCom serviceClientCom, repositoryCommentaire repositoryCommentaire) {
        this.serviceClientCom = serviceClientCom;
        this.repositoryCommentaire = repositoryCommentaire;
    }
    public void postCommentaire(commentaire commentaire){

            client clien  = this.serviceClientCom.lireOuEcrire(commentaire.getClient());
    commentaire.setClient(clien);

    // Déduction automatique du type de sentiment
    String texte = commentaire.getTexte().toLowerCase();

    if (texte.contains("bien") || texte.contains("meilleur") || texte.contains("cool") || texte.contains("super")) {
        commentaire.setTypeCommentaire(TypeSentiment.POSITIF);
    } else {
        commentaire.setTypeCommentaire(TypeSentiment.NEGATIF);
    }

        this.repositoryCommentaire.save(commentaire);
    }

    // recupere le commantaire celon  le type de commentaire mis dans lurl(NEGATIF,POSITIF)
    public List <commentaire> getAll(TypeSentiment typeCommentaire){

      if(typeCommentaire == null){
          return   this.repositoryCommentaire.findAll(); // cette methode permet de recuperer tous les commantaire au cas ou le typeCommentaire ne sera pas preciser dans lurl
      }else{
        return this.repositoryCommentaire.findByTypeCommentaire(typeCommentaire); // permet de recuperer le commentaire celon qui soit positif ou negatif
      }
      
    }


  //supprinmer commentaire a partir de id
    public void supprimerSentiment(Long id){
        this.repositoryCommentaire.deleteById(id);
    }

    public Optional<commentaire> getCom(Long id){
     return   this.repositoryCommentaire.findById(id);
    }

    public commentaire getCommentaires(Long id){
       return  repositoryCommentaire.findById(id).orElseThrow(() -> new IllegalArgumentException("Client not found"));
    }
    
    public void UpdateMessage(long id ,commentaire commentaire){
       commentaire commante =  this.getCommentaires(id);
        commante.setTexte(commentaire.getTexte());
        this.repositoryCommentaire.save(commante);
    }

}
