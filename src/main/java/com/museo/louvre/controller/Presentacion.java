package com.museo.louvre.controller;

import org.springframework.stereotype.Component;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Component("presentacion")
public class Presentacion {
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
            .withZone(ZoneId.of("Europe/Paris"));

    public String fecha(Instant instante) {
        return instante == null ? "—" : formato.format(instante);
    }
}
