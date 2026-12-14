// File: src/main/java/br/com/futline/api/service/JogadorStatsService.java
package br.com.futline.api.service;

import br.com.futline.api.dto.JogadorStatsDTO;
import br.com.futline.api.model.EventoCartao;
import br.com.futline.api.model.EventoGol;
import br.com.futline.api.model.Jogador;
import br.com.futline.api.repository.EventoCartaoRepository;
import br.com.futline.api.repository.EventoGolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Comparator;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class JogadorStatsService {

    @Autowired
    private EventoGolRepository eventoGolRepository;

    @Autowired
    private EventoCartaoRepository eventoCartaoRepository;

    public List<JogadorStatsDTO> getStats(Long timeId, Long campeonatoId) {
        // Busca todos os eventos de gols e cartões do time no campeonato
        List<EventoGol> gols = eventoGolRepository.findByPartidaCampeonatoId(campeonatoId);
        List<EventoCartao> cartoes = eventoCartaoRepository.findByPartidaCampeonatoId(campeonatoId);

        // Filtra para manter apenas os eventos do time específico
        Stream<Jogador> jogadoresDosGols = gols.stream()
                .filter(gol -> gol.getTime().getId().equals(timeId) && gol.getJogador() != null)
                .map(EventoGol::getJogador);

        Stream<Jogador> jogadoresDosCartoes = cartoes.stream()
                .filter(cartao -> cartao.getTime().getId().equals(timeId) && cartao.getJogador() != null)
                .map(EventoCartao::getJogador);

        // Combina as listas e cria um mapa de DTOs para cada jogador único
        Map<Long, JogadorStatsDTO> statsMap = Stream.concat(jogadoresDosGols, jogadoresDosCartoes)
                .distinct()
                .collect(Collectors.toMap(Jogador::getId, JogadorStatsDTO::new));

        // Calcula os gols
        gols.stream()
                .filter(gol -> gol.getTime().getId().equals(timeId) && gol.getJogador() != null)
                .forEach(gol -> {
                    JogadorStatsDTO dto = statsMap.get(gol.getJogador().getId());
                    if (dto != null) {
                        dto.setGols(dto.getGols() + 1);
                    }
                });

        // Calcula os cartões
        cartoes.stream()
                .filter(cartao -> cartao.getTime().getId().equals(timeId) && cartao.getJogador() != null)
                .forEach(cartao -> {
                    JogadorStatsDTO dto = statsMap.get(cartao.getJogador().getId());
                    if(dto != null) {
                        if ("Yellow".equalsIgnoreCase(cartao.getTipoCartao())) {
                            dto.setCartoesAmarelos(dto.getCartoesAmarelos() + 1);
                        } else if ("Red".equalsIgnoreCase(cartao.getTipoCartao())) {
                            dto.setCartoesVermelhos(dto.getCartoesVermelhos() + 1);
                        }
                    }
                });

        return statsMap.values().stream()
                .sorted(Comparator.comparing(dto -> dto.getJogador().getNome()))
                .collect(Collectors.toList());
    }
}