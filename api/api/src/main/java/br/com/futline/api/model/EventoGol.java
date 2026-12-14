// File: src/main/java/br/com/futline/api/model/EventoGol.java
package br.com.futline.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "eventos_gol")
public class EventoGol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "partida_id", nullable = false)
    private Partida partida;

    @ManyToOne
    @JoinColumn(name = "jogador_id") // Pode ser nulo para gol contra
    private Jogador jogador;

    @ManyToOne
    @JoinColumn(name = "time_id", nullable = false)
    private Time time;

    @Column(name = "minuto_gol")
    private String minutoGol;

    @Column(name = "tipo_gol")
    private String tipoGol;
}