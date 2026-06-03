package com.weg.mariaapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "/setor")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Setor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @OneToMany(mappedBy = "setor")
    private List<Equipamento> equipamentos;

    public Setor(String nome) {
        this.nome = nome;
    }

    public Setor(Long id) {
        this.id = id;
    }
}
