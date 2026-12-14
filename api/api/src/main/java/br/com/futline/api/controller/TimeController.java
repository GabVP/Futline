// File: src/main/java/br/com/futline/api/controller/TimeController.java
// Adicione o código completo abaixo no seu arquivo

package br.com.futline.api.controller;

import br.com.futline.api.model.Jogador;
import br.com.futline.api.model.Partida;
import br.com.futline.api.model.Time;
import br.com.futline.api.repository.CampeonatoRepository;
import br.com.futline.api.repository.JogadorRepository;
import br.com.futline.api.repository.PartidaRepository;
import br.com.futline.api.repository.TimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/times")
public class TimeController {

    @Autowired
    private TimeRepository timeRepository;

    @Autowired
    private JogadorRepository jogadorRepository;

    // Repositórios necessários para a nova busca
    @Autowired
    private CampeonatoRepository campeonatoRepository;

    @Autowired
    private PartidaRepository partidaRepository;

    @GetMapping
    public List<Time> listarTodos() {
        return timeRepository.findAll();
    }

    // ▼▼▼ NOVO MÉTODO ADICIONADO AQUI ▼▼▼
    @GetMapping("/ano/{ano}")
    public List<Time> listarPorAno(@PathVariable Integer ano) {
        // 1. Encontra o ID do campeonato pelo ano
        Long campeonatoId = campeonatoRepository.findByAno(ano)
                .orElseThrow(() -> new RuntimeException("Campeonato não encontrado para o ano: " + ano))
                .getId();

        // 2. Busca todas as partidas daquele campeonato
        List<Partida> partidas = partidaRepository.findByCampeonatoId(campeonatoId);

        // 3. Extrai os IDs únicos de todos os times (mandantes e visitantes) que participaram
        Set<Long> idsDosTimes = partidas.stream()
                .flatMap(partida -> Stream.of(partida.getTimeMandante().getId(), partida.getTimeVisitante().getId()))
                .collect(Collectors.toSet());

        // 4. Busca e retorna as informações completas dos times a partir dos IDs coletados
        return timeRepository.findAllById(idsDosTimes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Time> buscarPorId(@PathVariable Long id) {
        return timeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{timeId}/jogadores")
    public List<Jogador> listarJogadoresPorTime(@PathVariable Long timeId) {
        return jogadorRepository.findByTimeId(timeId);
    }
}