// File: src/main/java/br/com/futline/api/repository/EstatisticaPartidaRepository.java
package br.com.futline.api.repository;

import br.com.futline.api.model.EstatisticaPartida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstatisticaPartidaRepository extends JpaRepository<EstatisticaPartida, Long> {
}