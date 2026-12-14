// File: src/main/java/br/com/futline/api/repository/TimeRepository.java
package br.com.futline.api.repository;

import br.com.futline.api.model.Time;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TimeRepository extends JpaRepository<Time, Long> {
}