package com.example.guilherme.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.guilherme.entities.Pedidos;
import com.example.guilherme.repositories.PedidoRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository repository;

    public List<Pedidos> listarTodos() {
        return repository.findAll();
    }

    public Pedidos salvar(Pedidos pedido) {
        
        if (pedido.getValorTotal() == null || pedido.getValorTotal() <= 0) {
            throw new RuntimeException("Erro: O valor do pedido deve ser maior que zero!");
        }

        if (pedido.getCliente() == null || pedido.getCliente().getId() == null) {
            throw new RuntimeException("Erro: O pedido precisa de um cliente válido!");
        }

        return repository.save(pedido);
    }

    public List<Pedidos> buscarPedidosPorCliente(String nome) {
        return repository.findByClienteNomeContainingIgnoreCase(nome);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public Pedidos editar(Long id, Pedidos pedidoAtualizado) {
        Pedidos pedidoExistente = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        pedidoExistente.setDescricao(pedidoAtualizado.getDescricao());
        pedidoExistente.setValorTotal(pedidoAtualizado.getValorTotal());
        
        if (pedidoAtualizado.getCliente() != null) {
            pedidoExistente.setCliente(pedidoAtualizado.getCliente());
        }

        return repository.save(pedidoExistente);
    }
}
