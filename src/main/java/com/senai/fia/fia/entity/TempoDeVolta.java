package com.senai.fia.fia.entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Table
@Entity(name = "tempo_de_volta")
public class TempoDeVolta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column()
    private Integer minuto;

    @Column(nullable = false)
    private Integer segundo;

    @Column(nullable = false)
    private Integer milesimo;

    @Column(nullable = false)
    private String pista;

    @Column()
    private Integer piloto_id;

    @Column()
    private Integer carro_id;
}
