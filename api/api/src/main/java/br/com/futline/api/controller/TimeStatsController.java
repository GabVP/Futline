// File: src/main/java/br/com/futline/api/controller/TimeStatsController.java
package br.com.futline.api.controller;

import br.com.futline.api.dto.TimeStatsDTO;
import br.com.futline.api.service.TimeStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/times-stats")
public class TimeStatsController {

    @Autowired
    private TimeStatsService timeStatsService;

    @GetMapping("/ano/{ano}")
    public List<TimeStatsDTO> getStatsPorAno(@PathVariable Integer ano) {
        return timeStatsService.gerarTimeStats(ano);
    }
}