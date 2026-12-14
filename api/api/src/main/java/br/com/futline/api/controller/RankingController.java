// File: src/main/java/br/com/futline/api/controller/RankingController.java
package br.com.futline.api.controller;

import br.com.futline.api.dto.RankingDTO;
import br.com.futline.api.service.RankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ranking")
public class RankingController {

    @Autowired
    private RankingService rankingService;

    @GetMapping("/ano/{ano}")
    public List<RankingDTO> getRankingPorAno(@PathVariable Integer ano) {
        return rankingService.gerarRanking(ano);
    }
}