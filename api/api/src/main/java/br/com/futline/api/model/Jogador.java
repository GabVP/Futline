// File: src/main/java/br/com/futline/api/model/Jogador.java
package br.com.futline.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "jogadores")
public class Jogador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String posicao;

    private String numero;

    @ManyToOne
    @JoinColumn(name = "time_id")
    private Time time;
}