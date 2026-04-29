package com.example.guilherme.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.guilherme.entities.Clientes;
import com.example.guilherme.service.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Módulo de Clientes", description = "Operações destinadas ao gerenciamento e consulta de clientes da cafeteria")
@CrossOrigin(origins = "*")
@RestController
@RequestMapping(value = "/clientes")
public class ClienteController {

	@Autowired
	private ClienteService service;

	@Operation(summary = "Listagem Geral", description = "Retorna todos os registros de clientes para popular o sistema de gestão.")
	@GetMapping
	public List<Clientes> findAll() {
		return service.listarTodos();
	}
	
	
	@Operation(summary = "Registro de Cliente", description = "Insere um novo cliente no banco de dados com validação de campos obrigatórios.")
	@PostMapping
	public Clientes insert(@RequestBody Clientes cliente) {
		return service.salvar(cliente);
	}

	@GetMapping(value = "/busca")
	public List<Clientes> findByNome(@RequestParam String nome) {
		return service.buscarPorNome(nome);
	}
}
