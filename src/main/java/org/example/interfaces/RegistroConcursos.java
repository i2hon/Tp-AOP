package org.example.interfaces;

import org.example.modelo.Concurso;

import java.util.List;

public interface RegistroConcursos {
    public void crearConcurso(Concurso concurso);
    public List<String[]> concursosAbiertos();
}
