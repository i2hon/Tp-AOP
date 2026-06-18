package org.example.archivo;


import org.example.interfaces.RegistroInscriptos;
import org.example.modelo.Inscripto;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class InscriptosArchivo implements RegistroInscriptos {
    private void registrarInscriptosArchivo(String apellido, String nombre, int dni,
                                            String telefono, String email, int idConcurso){
        try {
            String inscripto = apellido + ", " + nombre + ", " + dni + ", " + telefono + ", " + email + ", " + idConcurso;
            Files.writeString(Paths.get("inscriptos.txt"),
                    inscripto + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        }catch (Exception e){
            throw new RuntimeException("Error al cargar el inscripto" + e);
        }
    }


    @Override
    public void crearInscripto(Inscripto iscripto) {
        registrarInscriptosArchivo(iscripto.apellidoInscripto(), iscripto.nombreInscripto(), iscripto.dni(),
                iscripto.telefono(), iscripto.email(), iscripto.idConcurso());
    }
}