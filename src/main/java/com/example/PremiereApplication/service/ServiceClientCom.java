package com.example.PremiereApplication.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
import com.example.PremiereApplication.model.client;
import com.example.PremiereApplication.repository.repositoryClientCom;

@Service
public class ServiceClientCom {
    private repositoryClientCom repositoryClientCom;

    public ServiceClientCom(repositoryClientCom repositoryClientCom) {
        this.repositoryClientCom = repositoryClientCom;
    }
    @ResponseStatus(value = org.springframework.http.HttpStatus.CREATED)
    @PostMapping(consumes  = "application/json")
    public void PostClient(client clien){
        client existingClient = this.repositoryClientCom.findByEmail(clien.getEmail()); 
        if(existingClient != null) {
            throw new IllegalArgumentException("Client with email " + clien.getEmail() + " already exists.");
        }else{
            this.repositoryClientCom.save(clien);
        }
        
    }


    public client getClient( Long id) {
        return this.repositoryClientCom.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));
    } 
    
    public List<client> getAllClients() {
        return this.repositoryClientCom.findAll();
    }

    public client lireOuEcrire(client clien) {
        client existingClient = this.repositoryClientCom.findByEmail(clien.getEmail());// ici on recherche si un le client est deja dans la bd
        if (existingClient == null) {
            existingClient = this.repositoryClientCom.save(clien);
        }
            return existingClient;

    }

    public void Update(Long id , client client){
      client existingClient =  this.getClient(id);
    if(existingClient.getId() == client.getId()){

      existingClient.setEmail(client.getEmail());
      existingClient.setTelephone(client.getTelephone());
      this.repositoryClientCom.save(client);
    }


    }



}
