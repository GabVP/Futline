// File: src/main/java/br/com/futline/api/service/EstatisticasService.java
package br.com.futline.api.service;

import br.com.futline.api.dto.GolsPorRodadaDTO;
import br.com.futline.api.dto.MandanteVisitanteStatsDTO;
import br.com.futline.api.model.EventoCartao;
import br.com.futline.api.model.Partida;
import br.com.futline.api.repository.EventoCartaoRepository;
import br.com.futline.api.repository.PartidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EstatisticasService {

    @Autowired
    private PartidaRepository partidaRepository;

    @Autowired
    private EventoCartaoRepository eventoCartaoRepository;

    // Método de stats mandante/visitante (continua o mesmo)
    public MandanteVisitanteStatsDTO gerarStatsMandanteVisitante(Long campeonatoId) {
        List<Partida> partidas = partidaRepository.findByCampeonatoId(campeonatoId);
        List<EventoCartao> cartoes = eventoCartaoRepository.findByPartidaCampeonatoId(campeonatoId);
        MandanteVisitanteStatsDTO stats = new MandanteVisitanteStatsDTO();
        for (Partida partida : partidas) {
            if (partida.getGolsMandante() > partida.getGolsVisitante()) {
                stats.setVitoriasMandante(stats.getVitoriasMandante() + 1);
                stats.setDerrotasVisitante(stats.getDerrotasVisitante() + 1);
            } else if (partida.getGolsVisitante() > partida.getGolsMandante()) {
                stats.setVitoriasVisitante(stats.getVitoriasVisitante() + 1);
                stats.setDerrotasMandante(stats.getDerrotasMandante() + 1);
            } else {
                stats.setEmpates(stats.getEmpates() + 1);
            }
        }
        for (EventoCartao cartao : cartoes) {
            boolean isMandante = cartao.getTime().getId().equals(cartao.getPartida().getTimeMandante().getId());
            if ("Yellow".equalsIgnoreCase(cartao.getTipoCartao())) {
                if(isMandante) stats.setCartoesAmarelosMandante(stats.getCartoesAmarelosMandante() + 1);
                else stats.setCartoesAmarelosVisitante(stats.getCartoesAmarelosVisitante() + 1);
            } else if ("Red".equalsIgnoreCase(cartao.getTipoCartao())) {
                if(isMandante) stats.setCartoesVermelhosMandante(stats.getCartoesVermelhosMandante() + 1);
                else stats.setCartoesVermelhosVisitante(stats.getCartoesVermelhosVisitante() + 1);
            }
        }
        return stats;
    }

    // ▼▼▼ LÓGICA ATUALIZADA AQUI ▼▼▼
    public List<GolsPorRodadaDTO> gerarGolsPorRodada(Long campeonatoId) {
        List<Partida> partidas = partidaRepository.findByCampeonatoId(campeonatoId);

        // Agrupa as partidas por número da rodada
        Map<Integer, List<Partida>> partidasPorRodada = partidas.stream()
                .collect(Collectors.groupingBy(Partida::getRodada));

        List<GolsPorRodadaDTO> resultado = new ArrayList<>();

        // Itera sobre o mapa de rodadas e calcula os gols para cada uma
        partidasPorRodada.forEach((rodada, listaDePartidas) -> {
            GolsPorRodadaDTO dto = new GolsPorRodadaDTO(rodada);

            long golsMandanteNaRodada = listaDePartidas.stream()
                    .mapToLong(Partida::getGolsMandante)
                    .sum();

            long golsVisitanteNaRodada = listaDePartidas.stream()
                    .mapToLong(Partida::getGolsVisitante)
                    .sum();

            dto.setGolsMandante(golsMandanteNaRodada);
            dto.setGolsVisitante(golsVisitanteNaRodada);
            resultado.add(dto);
        });

        resultado.sort(Comparator.comparingInt(GolsPorRodadaDTO::getRodada));

        return resultado;
    }
}