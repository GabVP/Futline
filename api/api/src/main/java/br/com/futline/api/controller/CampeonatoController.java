// File: src/main/java/br/com/futline/api/controller/CampeonatoController.java
package br.com.futline.api.controller;

import br.com.futline.api.model.Campeonato;
import br.com.futline.api.repository.CampeonatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/campeonatos")
public class CampeonatoController {

    @Autowired
    private CampeonatoRepository campeonatoRepository;

    @GetMapping
    public List<Campeonato> listarTodos() {
        // Retorna todos os campeonatos, ordenados pelo ano em ordem decrescente
        return campeonatoRepository.findAll(Sort.by(Sort.Direction.DESC, "ano"));
    }
}