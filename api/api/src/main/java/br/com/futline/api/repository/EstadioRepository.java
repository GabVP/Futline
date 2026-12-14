// File: src/main/java/br/com/futline/api/repository/EstadioRepository.java
package br.com.futline.api.repository;

import br.com.futline.api.model.Estadio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadioRepository extends JpaRepository<Estadio, Long> {
}