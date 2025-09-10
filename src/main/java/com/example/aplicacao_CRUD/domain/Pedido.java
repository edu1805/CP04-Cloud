package com.example.aplicacao_CRUD.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private @Getter @Setter Long id;

    private @Getter @Setter String descricao;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private @Getter @Setter Cliente cliente;
}
