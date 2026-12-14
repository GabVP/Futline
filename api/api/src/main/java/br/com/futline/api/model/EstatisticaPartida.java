// File: src/main/java/br/com/futline/api/model/EstatisticaPartida.java
package br.com.futline.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "estatisticas_partida")
public class EstatisticaPartida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "partida_id", nullable = false, unique = true)
    private Partida partida;

    @Column(name = "chutes_mandante")
    private Integer chutesMandante;

    @Column(name = "chutes_visitante")
    private Integer chutesVisitante;

    @Column(name = "chutes_a_gol_mandante")
    private Integer chutesAGolMandante;

    @Column(name = "chutes_a_gol_visitante")
    private Integer chutesAGolVisitante;

    @Column(name = "posse_bola_mandante_pct")
    private Integer posseBolaMandantePct;

    @Column(name = "posse_bola_visitante_pct")
    private Integer posseBolaVisitantePct;

    @Column(name = "passes_mandante")
    private Integer passesMandante;

    @Column(name = "passes_visitante")
    private Integer passesVisitante;

    @Column(name = "precisao_passe_mandante_pct")
    private Integer precisaoPasseMandantePct;

    @Column(name = "precisao_passe_visitante_pct")
    private Integer precisaoPasseVisitantePct;

    @Column(name = "faltas_mandante")
    private Integer faltasMandante;

    @Column(name = "faltas_visitante")
    private Integer faltasVisitante;

    @Column(name = "impedimentos_mandante")
    private Integer impedimentosMandante;

    @Column(name = "impedimentos_visitante")
    private Integer impedimentosVisitante;

    @Column(name = "escanteios_mandante")
    private Integer escanteiosMandante;

    @Column(name = "escanteios_visitante")
    private Integer escanteiosVisitante;
}