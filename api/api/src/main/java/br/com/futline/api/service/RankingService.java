// File: src/main/java/br/com/futline/api/service/RankingService.java
package br.com.futline.api.service;

import br.com.futline.api.dto.RankingDTO;
import br.com.futline.api.model.Campeonato;
import br.com.futline.api.model.EventoCartao;
import br.com.futline.api.model.Partida;
import br.com.futline.api.model.Time;
import br.com.futline.api.repository.CampeonatoRepository;
import br.com.futline.api.repository.EventoCartaoRepository;
import br.com.futline.api.repository.PartidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class RankingService {

    @Autowired
    private PartidaRepository partidaRepository;
    @Autowired
    private CampeonatoRepository campeonatoRepository;
    @Autowired
    private EventoCartaoRepository eventoCartaoRepository;

    public List<RankingDTO> gerarRanking(Integer ano) {
        Optional<Campeonato> campeonatoOpt = campeonatoRepository.findByAno(ano);
        if (campeonatoOpt.isEmpty()) {
            return Collections.emptyList();
        }
        Long campeonatoId = campeonatoOpt.get().getId();

        List<Partida> partidas = partidaRepository.findByCampeonatoId(campeonatoId);
        if (partidas.isEmpty()) {
            return Collections.emptyList();
        }

        Map<Long, Time> timesDaTemporada = partidas.stream()
                .flatMap(partida -> Stream.of(partida.getTimeMandante(), partida.getTimeVisitante()))
                .distinct()
                .collect(Collectors.toMap(Time::getId, Function.identity()));

        Map<Long, RankingDTO> rankingMap = timesDaTemporada.values().stream()
                .collect(Collectors.toMap(Time::getId, RankingDTO::new));

        // Cálculo de pontos e estatísticas de jogo
        for (Partida partida : partidas) {
            RankingDTO dtoMandante = rankingMap.get(partida.getTimeMandante().getId());
            RankingDTO dtoVisitante = rankingMap.get(partida.getTimeVisitante().getId());
            if (dtoMandante == null || dtoVisitante == null) continue;

            dtoMandante.setJogos(dtoMandante.getJogos() + 1);
            dtoVisitante.setJogos(dtoVisitante.getJogos() + 1);
            dtoMandante.setGolsPro(dtoMandante.getGolsPro() + partida.getGolsMandante());
            dtoMandante.setGolsContra(dtoMandante.getGolsContra() + partida.getGolsVisitante());
            dtoVisitante.setGolsPro(dtoVisitante.getGolsPro() + partida.getGolsVisitante());
            dtoVisitante.setGolsContra(dtoVisitante.getGolsContra() + partida.getGolsMandante());

            if (partida.getGolsMandante() > partida.getGolsVisitante()) {
                dtoMandante.setPontos(dtoMandante.getPontos() + 3);
                dtoMandante.setVitorias(dtoMandante.getVitorias() + 1);
                dtoVisitante.setDerrotas(dtoVisitante.getDerrotas() + 1);
            } else if (partida.getGolsVisitante() > partida.getGolsMandante()) {
                dtoVisitante.setPontos(dtoVisitante.getPontos() + 3);
                dtoVisitante.setVitorias(dtoVisitante.getVitorias() + 1);
                dtoMandante.setDerrotas(dtoMandante.getDerrotas() + 1);
            } else {
                dtoMandante.setPontos(dtoMandante.getPontos() + 1);
                dtoMandante.setEmpates(dtoMandante.getEmpates() + 1);
                dtoVisitante.setPontos(dtoVisitante.getPontos() + 1);
                dtoVisitante.setEmpates(dtoVisitante.getEmpates() + 1);
            }
        }

        // ▼▼▼ CORREÇÃO 1: LÓGICA DE CONTAGEM DE CARTÕES ▼▼▼
        // Agora compara com "Red" e "Yellow" (em inglês), como está no banco.
        List<EventoCartao> cartoesDaTemporada = eventoCartaoRepository.findByPartidaCampeonatoId(campeonatoId);
        for(EventoCartao cartao : cartoesDaTemporada) {
            RankingDTO dto = rankingMap.get(cartao.getTime().getId());
            if (dto != null) {
                if ("Red".equalsIgnoreCase(cartao.getTipoCartao())) { // Corrigido para "Red"
                    dto.setCartoesVermelhos(dto.getCartoesVermelhos() + 1);
                } else if ("Yellow".equalsIgnoreCase(cartao.getTipoCartao())) { // Corrigido para "Yellow"
                    dto.setCartoesAmarelos(dto.getCartoesAmarelos() + 1);
                }
            }
        }

        List<RankingDTO> rankingFinal = new ArrayList<>(rankingMap.values());
        rankingFinal.forEach(RankingDTO::calcularSaldoGols);

        // ▼▼▼ CORREÇÃO 2: LÓGICA DE ORDENAÇÃO EXPLÍCITA ▼▼▼
        // Esta forma é mais verbosa, mas garante a ordem correta sem ambiguidades.
        rankingFinal.sort((t1, t2) -> {
            // 1. Mais pontos (decrescente)
            int pontosCompare = Integer.compare(t2.getPontos(), t1.getPontos());
            if (pontosCompare != 0) return pontosCompare;

            // 2. Mais vitórias (decrescente)
            int vitoriasCompare = Integer.compare(t2.getVitorias(), t1.getVitorias());
            if (vitoriasCompare != 0) return vitoriasCompare;

            // 3. Melhor Saldo de Gols (decrescente)
            int saldoGolsCompare = Integer.compare(t2.getSaldoGols(), t1.getSaldoGols());
            if (saldoGolsCompare != 0) return saldoGolsCompare;

            // 4. Mais Gols Pró (decrescente)
            int golsProCompare = Integer.compare(t2.getGolsPro(), t1.getGolsPro());
            if (golsProCompare != 0) return golsProCompare;

            // 5. Menos Cartões Vermelhos (crescente)
            int vermelhosCompare = Integer.compare(t1.getCartoesVermelhos(), t2.getCartoesVermelhos());
            if (vermelhosCompare != 0) return vermelhosCompare;

            // 6. Menos Cartões Amarelos (crescente)
            return Integer.compare(t1.getCartoesAmarelos(), t2.getCartoesAmarelos());
        });

        // Atribui a posição final após a ordenação
        for (int i = 0; i < rankingFinal.size(); i++) {
            rankingFinal.get(i).setPosicao(i + 1);
        }

        return rankingFinal;
    }
}