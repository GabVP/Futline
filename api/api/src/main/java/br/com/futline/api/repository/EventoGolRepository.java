// File: src/main/java/br/com/futline/api/repository/EventoGolRepository.java
package br.com.futline.api.repository;

import br.com.futline.api.model.EventoGol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoGolRepository extends JpaRepository<EventoGol, Long> {

    @Query(value = "SELECT eg.* FROM eventos_gol eg " +
            "INNER JOIN partidas p ON eg.partida_id = p.id " +
            "WHERE p.campeonato_id = :campeonatoId", nativeQuery = true)
    List<EventoGol> findByPartidaCampeonatoId(@Param("campeonatoId") Long campeonatoId);
}