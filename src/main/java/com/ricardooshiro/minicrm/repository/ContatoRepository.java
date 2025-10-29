package com.ricardooshiro.minicrm.repository;

import com.ricardooshiro.minicrm.model.Contato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoRepository extends JpaRepository<Contato, Long> {
}