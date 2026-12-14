// File: src/main/java/br/com/futline/api/dto/RankingDTO.java
package br.com.futline.api.dto;

import br.com.futline.api.model.Time;
import lombok.Data;

@Data
public class RankingDTO {
    private int posicao;
    private Time time;
    private int pontos = 0;
    private int jogos = 0;
    private int vitorias = 0;
    private int empates = 0;
    private int derrotas = 0;
    private int golsPro = 0;
    private int golsContra = 0;
    private int saldoGols = 0;
    private int cartoesAmarelos = 0;
    private int cartoesVermelhos = 0;

    public RankingDTO(Time time) {
        this.time = time;
    }

    public void calcularSaldoGols() {
        this.saldoGols = this.golsPro - this.golsContra;
    }


}