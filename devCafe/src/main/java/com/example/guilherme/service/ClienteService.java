package com.example.guilherme.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.guilherme.entities.Clientes;
import com.example.guilherme.repositories.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public List<Clientes> listarTodos() {
        return repository.findAll();
    }

    public Clientes salvar(Clientes cliente) {
        if (cliente.getEmail() == null || !cliente.getEmail().contains("@")) {
            throw new RuntimeException("E-mail inválido!");
        }
        return repository.save(cliente);
    }

    public List<Clientes> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}
