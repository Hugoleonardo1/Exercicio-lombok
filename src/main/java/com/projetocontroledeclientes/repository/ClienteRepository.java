package com.projetocontroledeclientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetocontroledeclientes.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
