// File: src/main/java/br/com/futline/api/controller/EstatisticasController.java
package br.com.futline.api.controller;

import br.com.futline.api.dto.GolsPorRodadaDTO; // Novo import
import br.com.futline.api.dto.MandanteVisitanteStatsDTO;
import br.com.futline.api.model.Campeonato;
import br.com.futline.api.repository.CampeonatoRepository;
import br.com.futline.api.repository.JogadorRepository;
import br.com.futline.api.service.EstatisticasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/estatisticas")
public class EstatisticasController {

    @Autowired private JogadorRepository jogadorRepository;
    @Autowired private EstatisticasService estatisticasService;
    @Autowired private CampeonatoRepository campeonatoRepository;

    private Optional<Long> getCampeonatoId(Integer ano) {
        return campeonatoRepository.findByAno(ano).map(Campeonato::getId);
    }

    @GetMapping("/gols-por-posicao/ano/{ano}")
    public List<Map<String, Object>> getGolsPorPosicao(@PathVariable Integer ano) {
        return getCampeonatoId(ano).map(id -> {
            List<Object[]> results = jogadorRepository.countGolsByPosicao(id);
            return results.stream().map(record -> Map.of("posicao", record[0], "gols", record[1])).collect(Collectors.toList());
        }).orElse(Collections.emptyList());
    }

    @GetMapping("/evolucao-gols/ano/{ano}")
    public List<GolsPorRodadaDTO> getEvolucaoGols(@PathVariable Integer ano) {
        return getCampeonatoId(ano)
                .map(estatisticasService::gerarGolsPorRodada)
                .orElse(Collections.emptyList());
    }

    @GetMapping("/mandante-visitante/ano/{ano}")
    public MandanteVisitanteStatsDTO getMandanteVisitanteStats(@PathVariable Integer ano) {
        return getCampeonatoId(ano)
                .map(estatisticasService::gerarStatsMandanteVisitante)
                .orElse(new MandanteVisitanteStatsDTO());
    }
}