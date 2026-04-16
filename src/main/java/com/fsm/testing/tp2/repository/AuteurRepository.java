package com.fsm.testing.tp2.repository;

import com.fsm.testing.tp2.model.Auteur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuteurRepository extends JpaRepository<Auteur, Long> {
}