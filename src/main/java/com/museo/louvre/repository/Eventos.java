package com.museo.louvre.repository;

import com.museo.louvre.entity.Evento;
import org.springframework.data.jpa.repository.*;
import java.util.List;

public interface Eventos extends JpaRepository<Evento, Long>, JpaSpecificationExecutor<Evento> {
    List<Evento> findTop8ByOrderByFechaDescIdDesc();
}
