package com.example.guilherme.DTO;

import java.time.LocalDateTime;
import com.example.guilherme.entities.Pedidos;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Objeto de Transferência de Dados para Pedidos (Comandas)")
public class PedidoDTO {

    @Schema(description = "Identificador único da comanda no banco de dados", example = "105")
    private Long id;

    @Schema(description = "Descrição detalhada do item consumido", example = "Expresso Duplo com Leite")
    private String descricao;

    @Schema(description = "Valor total da comanda em Reais", example = "12.50")
    private Double valorTotal;

    @Schema(description = "Data e hora em que o pedido foi realizado")
    private LocalDateTime dataPedido;

    @Schema(description = "ID do cliente associado ao pedido", example = "1")
    private Long clienteId;

    @Schema(description = "Nome do cliente extraído do banco para exibição no frontend", example = "Giovani")
    private String clienteNome;

    public PedidoDTO() {
    }

    public PedidoDTO(Pedidos pedidos) {
        this.id = pedidos.getId();
        this.descricao = pedidos.getDescricao();
        this.valorTotal = pedidos.getValorTotal();
        this.dataPedido = pedidos.getDataPedido();
        this.clienteId = pedidos.getCliente().getId();
        this.clienteNome = pedidos.getCliente().getNome();
    }
    
    // --- GETTERS E SETTERS ---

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

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}

	public String getClienteNome() {
		return clienteNome;
	}

	public void setClienteNome(String clienteNome) {
		this.clienteNome = clienteNome;
	}
    
}