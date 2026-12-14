// File: src/main/java/br/com/futline/api/repository/CampeonatoRepository.java
package br.com.futline.api.repository;

import br.com.futline.api.model.Campeonato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional; // <-- ADICIONE ESTE IMPORT

@Repository
public interface CampeonatoRepository extends JpaRepository<Campeonato, Long> {

    // ADICIONE ESTE MÉTODO
    Optional<Campeonato> findByAno(Integer ano);
}