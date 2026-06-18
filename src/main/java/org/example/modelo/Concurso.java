package org.example.modelo;


import java.time.LocalDate;

public class Concurso {
    private int idConcurso;
    private String nombre;
    private LocalDate fechaInicioInscripcion;
    private LocalDate fechaFinInscripcion;

    public Concurso(int idConcurso, String nombre, LocalDate fechaInicioInscripcion, LocalDate fechaFinInscripcion){
        validarIdConcurso(idConcurso);
        validarNombre(nombre);
        validarFechas(fechaInicioInscripcion, fechaFinInscripcion);
        this.idConcurso = idConcurso;
        this.nombre = nombre;
        this.fechaInicioInscripcion = fechaInicioInscripcion;
        this.fechaFinInscripcion = fechaFinInscripcion;
    }

    private void validarIdConcurso(int idConcurso) {
        if(idConcurso<=0){
            throw new RuntimeException("el id del concurso es invalido");
        }
    }

    private void validarNombre(String nombre){
        if(nombre==null || nombre.isEmpty()){
            throw new RuntimeException("el nombre del concurso es invalido");
        }
    }

    private void validarFechas(LocalDate fechaInicioInscripcion, LocalDate fechaFinInscripcion){
        if((fechaFinInscripcion == null || fechaInicioInscripcion == null) ||
                fechaInicioInscripcion.isAfter(fechaFinInscripcion)){
            throw new RuntimeException("la fecha ingresada para el concurso es invalida");
        }
    }

    public int idConcurso(){
        return idConcurso;
    }

    public String nombreConcurso(){
        return nombre;
    }

    public LocalDate inicioConcurso(){
        return fechaInicioInscripcion;
    }

    public LocalDate finConcurso(){
        return fechaFinInscripcion;
    }
}