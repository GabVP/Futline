// File: src/main/java/br/com/futline/api/repository/EventoCartaoRepository.java
package br.com.futline.api.repository;

import br.com.futline.api.model.EventoCartao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EventoCartaoRepository extends JpaRepository<EventoCartao, Long> {
    List<EventoCartao> findByPartidaCampeonatoId(Long campeonatoId);
}