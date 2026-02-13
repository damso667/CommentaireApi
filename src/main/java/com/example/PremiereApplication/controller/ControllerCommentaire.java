package com.example.PremiereApplication.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.example.PremiereApplication.Enums.TypeSentiment;
import com.example.PremiereApplication.model.commentaire;
import com.example.PremiereApplication.service.ServiceCommentaire;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping(path = "commentaire", produces = MediaType.APPLICATION_JSON_VALUE)
public class ControllerCommentaire {
    private ServiceCommentaire serviceCommentaire;

    

    public ControllerCommentaire(ServiceCommentaire serviceCommentaire) {
        this.serviceCommentaire = serviceCommentaire;
    }


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public void postCommentaire(@RequestBody commentaire commentaire){
         this.serviceCommentaire.postCommentaire(commentaire);
    }

    @GetMapping
    public List<commentaire> recupAll(@RequestParam(required = false) TypeSentiment typeCommentaire ){
        return this.serviceCommentaire.getAll(typeCommentaire);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping(path = "{id}")
    public void supprimerSentiment(@PathVariable long id){
        this.serviceCommentaire.supprimerSentiment(id);
    }

    @PutMapping("{id}")
    public void PutMapping(long id, commentaire commentaire){
        this.serviceCommentaire.UpdateMessage(id, commentaire);
    }
    
    
}
