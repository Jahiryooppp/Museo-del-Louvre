package com.museo.louvre.service;

import com.museo.louvre.entity.Evento;
import com.museo.louvre.repository.Eventos;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Service
public class Bitacora {
    private final Eventos eventos;

    public Bitacora(Eventos eventos) {
        this.eventos = eventos;
    }

    public void registrar(String responsable, String accion, String entidad, Long id, String descripcion) {
        Evento evento = new Evento();
        evento.responsable = responsable;
        evento.accion = accion;
        evento.entidad = entidad;
        evento.identificador = id;
        evento.descripcion = descripcion;
        evento.ip = RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes atributos
                ? atributos.getRequest().getRemoteAddr() : "local";
        eventos.save(evento);
    }
}
