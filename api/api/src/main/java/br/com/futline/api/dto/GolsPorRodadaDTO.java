// File: src/main/java/br/com/futline/api/dto/GolsPorRodadaDTO.java
package br.com.futline.api.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class GolsPorRodadaDTO {

    private int rodada;
    private long golsMandante = 0;
    private long golsVisitante = 0;

    public GolsPorRodadaDTO(int rodada) {
        this.rodada = rodada;
    }
}