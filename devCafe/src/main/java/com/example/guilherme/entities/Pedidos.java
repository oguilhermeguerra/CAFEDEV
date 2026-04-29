package com.example.guilherme.entities;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_pedido")
public class Pedidos {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String descricao;
	private Double valorTotal;
	private LocalDateTime dataPedido;

	@ManyToOne
	@JoinColumn(name = "cliente_id")
	private Clientes clientes;

	// Construtor Vazio
	public Pedidos() {
		this.dataPedido = LocalDateTime.now();
	}

	// Construtor Completo
	public Pedidos(Long id, String descricao, Double valorTotal, LocalDateTime dataPedido, Clientes clientes) {
		super();
		this.id = id;
		this.descricao = descricao;
		this.valorTotal = valorTotal;
		this.dataPedido = dataPedido;
		this.clientes = clientes;
	}

	// Getters e Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Double getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(Double valorTotal) {
		this.valorTotal = valorTotal;
	}

	public LocalDateTime getDataPedido() {
		return dataPedido;
	}

	public void setDataPedido(LocalDateTime dataPedido) {
		this.dataPedido = dataPedido;
	}

	public Clientes getCliente() {
		return clientes;
	}

	public void setCliente(Clientes cliente) {
		this.clientes = cliente;
	}
}