package com.example.guilherme.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.guilherme.entities.Clientes;

@Repository
public interface ClienteRepository extends JpaRepository<Clientes, Long> {

	// Query Method: O Spring entende que deve buscar na coluna "nome"
	List<Clientes> findByNomeContainingIgnoreCase(String nome);
}
