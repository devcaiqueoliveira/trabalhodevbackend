package com.devcaiqueoliveira.trabalhodevbackend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "tarefas")
public class Tarefa {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(name = "data_entrega")
    private LocalDate dataEntrega;

    private String responsavel;
}
