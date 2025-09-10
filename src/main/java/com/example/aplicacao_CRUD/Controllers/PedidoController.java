package com.example.aplicacao_CRUD.Controllers;

import com.example.aplicacao_CRUD.domain.Cliente;
import com.example.aplicacao_CRUD.domain.Pedido;
import com.example.aplicacao_CRUD.dtos.PedidoDTO;
import com.example.aplicacao_CRUD.repositories.ClienteRepository;
import com.example.aplicacao_CRUD.repositories.PedidoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;

    public PedidoController(PedidoRepository pedidoRepo, ClienteRepository clienteRepo) {
        this.pedidoRepo = pedidoRepo;
        this.clienteRepo = clienteRepo;
    }

    @GetMapping
    public List<Pedido> listar() {
        return pedidoRepo.findAll();
    }

    @PostMapping("/criar-pedido")
    public Pedido criar(@RequestBody PedidoDTO dto) {
        Cliente cliente = clienteRepo.findById(dto.clienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Pedido pedido = new Pedido();
        pedido.setDescricao(dto.descricao());
        pedido.setCliente(cliente);

        return pedidoRepo.save(pedido);
    }

    @PutMapping("/editar-pedido/{id}")
    public Pedido editar(@PathVariable Long id, @RequestBody PedidoDTO dto) {
        Pedido pedido = pedidoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        Cliente cliente = clienteRepo.findById(dto.clienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        pedido.setDescricao(dto.descricao());
        pedido.setCliente(cliente);

        return pedidoRepo.save(pedido);
    }

    @DeleteMapping("/deletar-pedido/{id}")
    public void deletar(@PathVariable Long id) {
        pedidoRepo.deleteById(id);
    }
}
