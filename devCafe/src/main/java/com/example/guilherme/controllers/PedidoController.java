package com.example.guilherme.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.guilherme.DTO.PedidoDTO;
import com.example.guilherme.entities.Pedidos;
import com.example.guilherme.service.PedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Módulo de Comandas", description = "Controle de pedidos, atualizações de valores e exclusões")
@RestController
@RequestMapping(value = "/pedidos")
@CrossOrigin(origins = "http://localhost:5173")
public class PedidoController {

    @Autowired
    private PedidoService service;
    
    @Operation(summary = "Consulta de Comandas (DTO)", description = "Retorna a lista de pedidos integrando o nome do cliente através do padrão DTO.")
    @GetMapping
    public List<PedidoDTO> findAll() {
        List<Pedidos> list = service.listarTodos();
        return list.stream().map(x -> new PedidoDTO(x)).collect(Collectors.toList());
    }

    @PostMapping
    public Pedidos insert(@RequestBody Pedidos pedido) {
        return service.salvar(pedido);
    }

    @GetMapping(value = "/busca-cliente")
    public List<PedidoDTO> findByCliente(@RequestParam String nome) {
        List<Pedidos> list = service.buscarPedidosPorCliente(nome);
        return list.stream().map(x -> new PedidoDTO(x)).collect(Collectors.toList());
    }
    
    @Operation(summary = "Remover Registro", description = "Exclui permanentemente um pedido do histórico do sistema.")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deletar(id);
    }
    
    @Operation(summary = "Atualizar Comanda", description = "Modifica os dados de uma comanda ativa utilizando o ID como referência de busca.")
    @PutMapping("/{id}")
    public Pedidos update(@PathVariable Long id, @RequestBody Pedidos pedido) {
        return service.editar(id, pedido);
    }
}