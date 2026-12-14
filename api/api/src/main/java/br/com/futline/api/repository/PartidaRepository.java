// File: src/main/java/br/com/futline/api/repository/PartidaRepository.java
package br.com.futline.api.repository;

import br.com.futline.api.model.Partida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List; // <-- ADICIONE ESTE IMPORT

@Repository
public interface PartidaRepository extends JpaRepository<Partida, Long> {

    // ADICIONE ESTES MÉTODOS
    List<Partida> findByCampeonatoId(Long campeonatoId);

    List<Partida> findByCampeonatoIdAndRodada(Long campeonatoId, Integer rodada);
}