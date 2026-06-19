package org.example.aspectos;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
public class LogAspect {

    //@Before("@annotation(org.example.aspectos.Log)")
    @Before("execution(* *(..)) && @annotation(org.example.aspectos.Log)")
    public void logInvocation(JoinPoint jp) {

        //Obtener el nombre del metodo
        String nombreMetodo = jp.getSignature().getName();

        //Obtener los parámetros del metodo
        Object[] argumentos = jp.getArgs();

        String parametros = "";

        //comprueba si ahi parametros
        if(argumentos.length == 0) {
            parametros = "sin parametros";
        } else {
            for (int i = 0; i < argumentos.length; i++) {
                parametros += String.valueOf(argumentos[i]);
                if (i < argumentos.length - 1) {
                    parametros += "|";
                }
            }
        }

        //la feccha con hora, min y seg
        String fecha = LocalDateTime.now().format(DateTimeFormatter.
                ofPattern("yyyy/MM/dd HH:mm:ss"));

        String texto = nombreMetodo + ", " + parametros + ", " + fecha;

        try {
            Files.writeString(
                    Path.of("log.txt"),
                    texto + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

