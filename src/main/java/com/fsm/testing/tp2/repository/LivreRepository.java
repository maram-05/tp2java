package com.fsm.testing.tp2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fsm.testing.tp2.model.Livre;


public interface LivreRepository extends JpaRepository<Livre, Long> {
}