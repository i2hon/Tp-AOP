package org.example.archivo;

import org.example.interfaces.RegistroConcursos;
import org.example.modelo.Concurso;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ConcursoArchivo implements RegistroConcursos {
    public void registrarConcursoArchivo(int idConcurso, String nombre,
                                         LocalDate fechaInicioInscripcion, LocalDate fechaFinInscripcion){
        try {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            String concurso = idConcurso + ", " + nombre + ", "
                    + fechaInicioInscripcion.format(formato)  + ", " + fechaFinInscripcion.format(formato);

            Files.writeString(Paths.get("concursos.txt"),
                    concurso + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        }catch (Exception e){
            throw new RuntimeException("Error al cargar el concurso" + e);
        }
    }

    @Override
    public List<String[]> concursosAbiertos(){
        try {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return Files.readAllLines(Paths.get("concursos.txt")).stream().map(linea -> linea.split(", ")).
                    filter(dato -> {
                        LocalDate hoy = LocalDate.now();
                        LocalDate inicioConcurso = LocalDate.parse(dato[2], formato);
                        LocalDate finDeConcurso = LocalDate.parse(dato[3], formato);
                        return (hoy.equals(inicioConcurso) || hoy.isAfter(inicioConcurso)) &&
                                (hoy.equals(finDeConcurso) || hoy.isBefore(finDeConcurso));

                    }).toList();
        }catch (Exception e){
            throw new RuntimeException("error al recuperar los concursos: " + e);
        }
    }

    @Override
    public void crearConcurso(Concurso concurso) {
        registrarConcursoArchivo(concurso.idConcurso(), concurso.nombreConcurso(),
                concurso.inicioConcurso(), concurso.finConcurso());
    }
}