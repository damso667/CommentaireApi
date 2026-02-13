package com.example.PremiereApplication.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.PremiereApplication.model.Employer;
import com.example.PremiereApplication.repository.EmployerRepository;

@Service
public class EmployerService {
   
    @Autowired
    private EmployerRepository employerRepository;

    public Employer SauvegardeEmployer(String nom,String email,String lieu_de_residence,String mot_de_passe,MultipartFile file) throws IOException{
      Employer employer = new Employer();

       employer.setNom(nom);
       employer.setEmail(email);
       employer.setLieu_residance(lieu_de_residence);
       employer.setMot_de_passe(mot_de_passe);
       employer.setData(file.getBytes());
     return  employerRepository.save(employer);
       
    }

    public List<Employer> getAll(){
        return employerRepository.findAll();
    }
}
