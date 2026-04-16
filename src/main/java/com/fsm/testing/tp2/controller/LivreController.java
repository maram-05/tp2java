package com.fsm.testing.tp2.controller;

import com.fsm.testing.tp2.model.Livre; // ✅ IMPORT IMPORTANT
import com.fsm.testing.tp2.service.LivreService;
import com.fsm.testing.tp2.service.AuteurService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LivreController {

    private final LivreService livreService;
    private final AuteurService auteurService;

    public LivreController(LivreService livreService, AuteurService auteurService) {
        this.livreService = livreService;
        this.auteurService = auteurService;
    }

    // ✅ PAGE HOME
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // ✅ LISTE DES LIVRES
    @GetMapping("/livres")
    public String list(Model model) {
        model.addAttribute("livres", livreService.getAll());
        model.addAttribute("auteurs", auteurService.getAll()); // Ajouté pour le formulaire en bas de liste
        return "livres";
    }

    // ✅ FORMULAIRE AJOUT (Page séparée)
    @GetMapping("/add-livre")
    public String form(Model model) {
        model.addAttribute("livre", new Livre());
        model.addAttribute("auteurs", auteurService.getAll());
        return "add-livre";
    }

    // ✅ SAUVEGARDE (Via formulaire th:object)
    @PostMapping("/save-livre")
    public String save(@ModelAttribute Livre livre) {
        livreService.save(livre);
        return "redirect:/livres";
    }

    // ✅ AJOUT (Via paramètres directs dans livres.html)
    @PostMapping("/livres/add")
    public String addLivre(@RequestParam String isbn,
                          @RequestParam String titre,
                          @RequestParam int annee,
                          @RequestParam Long auteurId) {
        Livre l = new Livre();
        l.setIsbn(isbn);
        l.setTitre(titre);
        l.setAnnee(annee);
        
        auteurService.getAuteurById(auteurId).ifPresent(l::setAuteur);
        
        livreService.save(l);
        return "redirect:/livres";
    }

    // ✅ SUPPRESSION
    @GetMapping("/livres/delete/{id}")
    public String delete(@PathVariable Long id) {
        livreService.delete(id);
        return "redirect:/livres";
    }
}