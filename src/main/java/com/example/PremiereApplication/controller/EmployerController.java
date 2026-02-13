package com.example.PremiereApplication.controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PremiereApplication.service.EmployerService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.PremiereApplication.model.Employer;



@RestController
@RequestMapping("/api")
public class EmployerController {
    @Autowired
    private EmployerService employerService;

    @PostMapping("/envoyer")
    public Employer postMethodName(@RequestParam("nom") String nom,@RequestParam("email") String email,@RequestParam("lieu_de_residence") String lieu_de_residence,@RequestParam("mot_de_passe") String mot_de_passe,@RequestParam("file") MultipartFile file) throws IOException {
       
       
         return  employerService.SauvegardeEmployer(nom,email,lieu_de_residence,mot_de_passe,file);
        
       
    }
    @GetMapping("/all")
    public List <Employer> getAll(){
       return employerService.getAll();
    }
    
}
