// File: src/main/java/br/com/futline/api/dto/TimeStatsDTO.java
package br.com.futline.api.dto;

import br.com.futline.api.model.Time;
import lombok.Data;

@Data
public class TimeStatsDTO {
    private Time time;
    private int vitorias = 0;
    private int empates = 0;
    private int derrotas = 0;
    private int golsPro = 0;
    private String artilheiroNome = "N/A";
    private int artilheiroGols = 0;

    public TimeStatsDTO(Time time) {
        this.time = time;
    }
}