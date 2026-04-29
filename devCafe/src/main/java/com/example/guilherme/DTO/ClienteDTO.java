package com.example.guilherme.DTO;

import com.example.guilherme.entities.Clientes;

public class ClienteDTO {

	private Long id;
	private String nome;
	private String email;

	public ClienteDTO() {
	}

	public ClienteDTO(Long id, String nome, String email) {
		this.id = id;
		this.nome = nome;
		this.email = email;
	}

	// Construtor que transforma a Entidade em DTO
	public ClienteDTO(Clientes clientes) {
		this.id = clientes.getId();
		this.nome = clientes.getNome();
		this.email = clientes.getEmail();
	}

	// Getters e Setters
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
}