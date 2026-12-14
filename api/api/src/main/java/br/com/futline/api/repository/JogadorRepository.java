package br.com.futline.api.repository;

import br.com.futline.api.model.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JogadorRepository extends JpaRepository<Jogador, Long> {

    List<Jogador> findByTimeId(Long timeId);

    @Query(value = "SELECT " +
            "    j.posicao, " +
            "    COUNT(eg.id) AS total_gols " +
            "FROM " +
            "    jogadores j " +
            "JOIN " +
            "    eventos_gol eg ON j.id = eg.jogador_id " +
            "JOIN " +
            "    partidas p ON eg.partida_id = p.id " +
            "WHERE " +
            "    p.campeonato_id = :campeonatoId AND j.posicao IS NOT NULL " +
            "GROUP BY " +
            "    j.posicao " +
            "ORDER BY " +
            "    total_gols DESC",
            nativeQuery = true)
    List<Object[]> countGolsByPosicao(@Param("campeonatoId") Long campeonatoId);
}