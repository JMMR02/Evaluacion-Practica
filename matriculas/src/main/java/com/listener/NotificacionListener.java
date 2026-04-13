package com.jmmr.matriculas.listener;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.jmmr.matriculas.evento.MatriculaCreadaEvento;
import com.jmmr.matriculas.modelo.entidad.Matricula;

@Component
public class NotificacionListener {

    @Async
    @EventListener
    public void manejarMatriculaCreada(MatriculaCreadaEvento evento) {
        try {
            Thread.sleep(1000); // simula procesamiento asíncrono
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Matricula m = evento.getMatricula();

        System.out.println("========== NOTIFICACIÓN ASÍNCRONA ==========");
        System.out.println("Nueva matrícula registrada");
        System.out.println("Curso: " + m.getFkIdCurso().getNombreCurso());
        System.out.println("Estudiante: " + m.getFkIdEstudiante().getNombreEstudiante());
        System.out.println("Fecha: " + m.getFechaMatricula());
        System.out.println("Descripción: " + m.getDescripcionMatricula());
        System.out.println("============================================");
    }
}