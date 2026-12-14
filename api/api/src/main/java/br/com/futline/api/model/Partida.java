// File: src/main/java/br/com/futline/api/model/Partida.java
package br.com.futline.api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Entity
@Table(name = "partidas")
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "campeonato_id", nullable = false)
    private Campeonato campeonato;

    @Column(nullable = false)
    private Integer rodada;

    @Column(name = "data_partida")
    private LocalDate dataPartida;

    @Column(name = "hora_partida")
    private LocalTime horaPartida;

    @ManyToOne
    @JoinColumn(name = "time_mandante_id", nullable = false)
    private Time timeMandante;

    @ManyToOne
    @JoinColumn(name = "time_visitante_id", nullable = false)
    private Time timeVisitante;

    @ManyToOne
    @JoinColumn(name = "tecnico_mandante_id")
    private Tecnico tecnicoMandante;

    @ManyToOne
    @JoinColumn(name = "tecnico_visitante_id")
    private Tecnico tecnicoVisitante;

    @ManyToOne
    @JoinColumn(name = "estadio_id")
    private Estadio estadio;

    @Column(name = "gols_mandante")
    private Integer golsMandante;

    @Column(name = "gols_visitante")
    private Integer golsVisitante;

    @Column(name = "formacao_mandante")
    private String formacaoMandante;

    @Column(name = "formacao_visitante")
    private String formacaoVisitante;
}