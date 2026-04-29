package com.example.guilherme.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.guilherme.entities.Pedidos;

@Repository
public interface PedidoRepository extends JpaRepository<Pedidos, Long> {

	List<Pedidos> findByClienteNomeContainingIgnoreCase(String nomeCliente);
}
