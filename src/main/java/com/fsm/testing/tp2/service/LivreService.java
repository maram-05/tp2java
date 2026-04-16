package com.fsm.testing.tp2.service;

import com.fsm.testing.tp2.model.Livre;
import com.fsm.testing.tp2.repository.LivreRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivreService {

    private final LivreRepository repo;

    public LivreService(LivreRepository repo) {
        this.repo = repo;
    }

    // ✅ récupérer tous les livres
    public List<Livre> getAll() {
        return repo.findAll();
    }

    // ✅ sauvegarder un livre
    public Livre save(Livre livre) {
        return repo.save(livre);
    }

    // ✅ supprimer
    public void delete(Long id) {
        repo.deleteById(id);
    }
}