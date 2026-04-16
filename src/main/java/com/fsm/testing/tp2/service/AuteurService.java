package com.fsm.testing.tp2.service;

import com.fsm.testing.tp2.model.Auteur;
import com.fsm.testing.tp2.repository.AuteurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuteurService {

    @Autowired
    private AuteurRepository repo;

    public List<Auteur> getAll() {
        return repo.findAll();
    }

    public Optional<Auteur> getAuteurById(Long id) {
        return repo.findById(id);
    }

    public Auteur save(Auteur auteur) {
        return repo.save(auteur);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}