// File: src/main/java/br/com/futline/api/dto/MandanteVisitanteStatsDTO.java
package br.com.futline.api.dto;

import lombok.Data;

@Data
public class MandanteVisitanteStatsDTO {
    private long vitoriasMandante = 0;
    private long vitoriasVisitante = 0;
    private long empates = 0;
    private long derrotasMandante = 0;
    private long derrotasVisitante = 0;
    private long cartoesAmarelosMandante = 0;
    private long cartoesAmarelosVisitante = 0;
    private long cartoesVermelhosMandante = 0;
    private long cartoesVermelhosVisitante = 0;
}