// File: src/main/java/br/com/futline/api/model/EventoCartao.java
package br.com.futline.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "eventos_cartao")
public class EventoCartao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "partida_id", nullable = false)
    private Partida partida;

    @ManyToOne
    @JoinColumn(name = "jogador_id", nullable = false)
    private Jogador jogador;

    @ManyToOne
    @JoinColumn(name = "time_id", nullable = false)
    private Time time;

    @Column(name = "tipo_cartao", nullable = false)
    private String tipoCartao;

    @Column(name = "minuto_cartao")
    private String minutoCartao;
}