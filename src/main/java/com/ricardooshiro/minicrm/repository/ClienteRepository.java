package com.ricardooshiro.minicrm.repository;

import com.ricardooshiro.minicrm.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
