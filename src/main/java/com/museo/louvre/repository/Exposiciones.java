package com.museo.louvre.repository;

import com.museo.louvre.entity.Exposicion;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import java.util.Optional;

public interface Exposiciones extends JpaRepository<Exposicion, Long>, JpaSpecificationExecutor<Exposicion> {
    Optional<Exposicion> findByIdAndEliminadaFalse(long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select e from Exposicion e where e.id = :id and e.eliminada = false")
    Optional<Exposicion> bloquearFila(long id);
}
