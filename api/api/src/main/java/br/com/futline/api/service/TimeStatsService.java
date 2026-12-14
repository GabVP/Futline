// File: src/main/java/br/com/futline/api/service/TimeStatsService.java
package br.com.futline.api.service;

import br.com.futline.api.dto.TimeStatsDTO;
import br.com.futline.api.model.*;
import br.com.futline.api.repository.CampeonatoRepository;
import br.com.futline.api.repository.EventoGolRepository;
import br.com.futline.api.repository.PartidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class TimeStatsService {

    @Autowired
    private PartidaRepository partidaRepository;
    @Autowired
    private CampeonatoRepository campeonatoRepository;
    @Autowired
    private EventoGolRepository eventoGolRepository;

    public List<TimeStatsDTO> gerarTimeStats(Integer ano) {
        Optional<Campeonato> campeonatoOpt = campeonatoRepository.findByAno(ano);
        if (campeonatoOpt.isEmpty()) return Collections.emptyList();
        Long campeonatoId = campeonatoOpt.get().getId();

        List<Partida> partidas = partidaRepository.findByCampeonatoId(campeonatoId);
        if (partidas.isEmpty()) return Collections.emptyList();

        Map<Long, Time> timesDaTemporada = partidas.stream()
                .flatMap(p -> Stream.of(p.getTimeMandante(), p.getTimeVisitante()))
                .distinct()
                .collect(Collectors.toMap(Time::getId, Function.identity()));

        Map<Long, TimeStatsDTO> statsMap = timesDaTemporada.values().stream()
                .collect(Collectors.toMap(Time::getId, TimeStatsDTO::new));

        for (Partida partida : partidas) {
            TimeStatsDTO dtoMandante = statsMap.get(partida.getTimeMandante().getId());
            TimeStatsDTO dtoVisitante = statsMap.get(partida.getTimeVisitante().getId());
            dtoMandante.setGolsPro(dtoMandante.getGolsPro() + partida.getGolsMandante());
            dtoVisitante.setGolsPro(dtoVisitante.getGolsPro() + partida.getGolsVisitante());
            if (partida.getGolsMandante() > partida.getGolsVisitante()) {
                dtoMandante.setVitorias(dtoMandante.getVitorias() + 1);
                dtoVisitante.setDerrotas(dtoVisitante.getDerrotas() + 1);
            } else if (partida.getGolsVisitante() > partida.getGolsMandante()) {
                dtoVisitante.setVitorias(dtoVisitante.getVitorias() + 1);
                dtoMandante.setDerrotas(dtoMandante.getDerrotas() + 1);
            } else {
                dtoMandante.setEmpates(dtoMandante.getEmpates() + 1);
                dtoVisitante.setEmpates(dtoVisitante.getEmpates() + 1);
            }
        }

        List<EventoGol> golsDaTemporada = eventoGolRepository.findByPartidaCampeonatoId(campeonatoId);
        Map<Long, Map<String, Long>> golsPorJogador = golsDaTemporada.stream()
                .filter(gol -> gol.getJogador() != null)
                .collect(Collectors.groupingBy(
                        gol -> gol.getTime().getId(),
                        Collectors.groupingBy(gol -> gol.getJogador().getNome(), Collectors.counting())
                ));

        statsMap.forEach((timeId, dto) -> {
            Map<String, Long> artilheirosDoTime = golsPorJogador.get(timeId);
            if (artilheirosDoTime != null) {
                artilheirosDoTime.entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .ifPresent(artilheiro -> {
                            dto.setArtilheiroNome(artilheiro.getKey());
                            dto.setArtilheiroGols(artilheiro.getValue().intValue());
                        });
            }
        });
        return new ArrayList<>(statsMap.values());
    }
}