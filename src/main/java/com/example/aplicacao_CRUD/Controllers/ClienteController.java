package com.example.aplicacao_CRUD.Controllers;

import com.example.aplicacao_CRUD.domain.Cliente;
import com.example.aplicacao_CRUD.repositories.ClienteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteRepository repo;

    public ClienteController(ClienteRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Cliente> listar() {
        return repo.findAll();
    }

    @PostMapping("/criar-cliente")
    public Cliente criar(@RequestBody Cliente cliente) {
        return repo.save(cliente);
    }

    @PutMapping("/atualizar-cliente/{id}")
    public Cliente atualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        cliente.setId(id);
        return repo.save(cliente);
    }

    @DeleteMapping("/deletar-cliente/{id}")
    public void deletar(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
