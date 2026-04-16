package com.fsm.testing.tp2.controller;

import com.fsm.testing.tp2.model.Auteur;
import com.fsm.testing.tp2.service.AuteurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuteurController {


    @Autowired
    private AuteurService service;

    // 📌 Afficher la liste des auteurs
    @GetMapping("/auteurs")
    public String listAuteurs(Model model) {
        model.addAttribute("auteurs", service.getAll());
        return "auteurs";
    }

    // 📌 Formulaire d'ajout (page séparée)
    @GetMapping("/add-auteur")
    public String form(Model model) {
        model.addAttribute("auteur", new Auteur());
        return "add-auteur";
    }

    // 📌 Sauvegarder un auteur (depuis add-auteur.html)
    @PostMapping("/save-auteur")
    public String save(@ModelAttribute Auteur auteur) {
        service.save(auteur);
        return "redirect:/auteurs";
    }

    // 📌 Ajouter un auteur (depuis formulaire inline dans auteurs.html)
    @PostMapping("/auteurs/add")
    public String addAuteur(@RequestParam String nom,
                            @RequestParam String prenom) {

        Auteur a = new Auteur();
        a.setNom(nom);
        a.setPrenom(prenom);

        service.save(a);

        return "redirect:/auteurs";
    }

    // 📌 Supprimer un auteur
    @GetMapping("/auteurs/delete/{id}")
    public String deleteAuteur(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/auteurs";
    }
}