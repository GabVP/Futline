// File: src/main/java/br/com/futline/api/controller/JogadorController.java
package br.com.futline.api.controller;

import br.com.futline.api.dto.JogadorStatsDTO;
import br.com.futline.api.model.Campeonato;
import br.com.futline.api.repository.CampeonatoRepository;
import br.com.futline.api.service.JogadorStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jogadores")
public class JogadorController {

    @Autowired
    private JogadorStatsService jogadorStatsService;

    @Autowired
    private CampeonatoRepository campeonatoRepository;

    @GetMapping("/time/{timeId}/ano/{ano}")
    public List<JogadorStatsDTO> getJogadoresStats(@PathVariable Long timeId, @PathVariable Integer ano) {
        Optional<Campeonato> campeonatoOpt = campeonatoRepository.findByAno(ano);
        if (campeonatoOpt.isPresent()) {
            return jogadorStatsService.getStats(timeId, campeonatoOpt.get().getId());
        }
        return Collections.emptyList();
    }
}