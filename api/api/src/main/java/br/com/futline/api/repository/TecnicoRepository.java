// File: src/main/java/br/com/futline/api/repository/TecnicoRepository.java
package br.com.futline.api.repository;

import br.com.futline.api.model.Tecnico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TecnicoRepository extends JpaRepository<Tecnico, Long> {
}