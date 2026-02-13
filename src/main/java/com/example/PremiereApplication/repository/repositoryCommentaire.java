package com.example.PremiereApplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PremiereApplication.Enums.TypeSentiment;
import com.example.PremiereApplication.model.commentaire;

public interface repositoryCommentaire extends JpaRepository<commentaire, Long> {

  List<commentaire> findByTypeCommentaire(TypeSentiment TypeCommantaire);
}
