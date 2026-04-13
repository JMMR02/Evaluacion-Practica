package com.jmmr.matriculas.evento;

import com.jmmr.matriculas.modelo.entidad.Matricula;

public class MatriculaCreadaEvento {

    private final Matricula matricula;

    public MatriculaCreadaEvento(Matricula matricula) {
        this.matricula = matricula;
    }

    public Matricula getMatricula() {
        return matricula;
    }
}