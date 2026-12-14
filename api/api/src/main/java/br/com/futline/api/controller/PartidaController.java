// File: src/main/java/br/com/futline/api/controller/PartidaController.java
package br.com.futline.api.controller;

import br.com.futline.api.model.Partida;
import br.com.futline.api.repository.CampeonatoRepository;
import br.com.futline.api.repository.PartidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/partidas")
public class PartidaController {

    @Autowired
    private PartidaRepository partidaRepository;

    @Autowired
    private CampeonatoRepository campeonatoRepository;

    // Endpoint para buscar partidas por ano e rodada
    // Ex: GET /api/partidas/ano/2023/rodada/1
    @GetMapping("/ano/{ano}/rodada/{rodada}")
    public List<Partida> listarPartidasPorRodada(@PathVariable Integer ano, @PathVariable Integer rodada) {
        // A forma correta e mais elegante de fazer a busca encadeada:
        return campeonatoRepository.findByAno(ano)
                .map(campeonato -> partidaRepository.findByCampeonatoIdAndRodada(campeonato.getId(), rodada)) // Se encontrou o campeonato, usa o ID para buscar as partidas
                .orElse(Collections.emptyList()); // Se não encontrou o campeonato pelo ano, retorna uma lista vazia
    }
}