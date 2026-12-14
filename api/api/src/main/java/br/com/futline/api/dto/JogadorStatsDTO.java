// File: src/main/java/br/com/futline/api/dto/JogadorStatsDTO.java
package br.com.futline.api.dto;

import br.com.futline.api.model.Jogador;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class JogadorStatsDTO {

    private Jogador jogador;
    private int gols = 0;
    private int assistencias = 0; // Não temos dados para isso, então será sempre 0
    private int cartoesAmarelos = 0;
    private int cartoesVermelhos = 0;

    public JogadorStatsDTO(Jogador jogador) {
        this.jogador = jogador;
    }
}