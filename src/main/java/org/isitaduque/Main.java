package org.isitaduque;
import org.isitaduque.agregacion.Equipo;
import org.isitaduque.agregacion.Jugador;
import org.isitaduque.asociacion.Curso;
import org.isitaduque.asociacion.Profesor;
import org.isitaduque.composicion.Casa;
import org.isitaduque.composicion.Habitacion;

public class Main {
    public static void main(String[] args) {
        //Composicion
        System.out.println("Composicion");
        Casa miCasa = new Casa("Av. Santander 42", "Azul", new Habitacion(101, 20));
        miCasa.openDoor();
        System.out.println();

        //Agregación
        System.out.println("Agregación");
        Jugador jugador1 = new Jugador("Leonardo Messiño", "Delantero");
        Equipo miEquipo = new Equipo("Junior", "Monaco");
        miEquipo.addPlayer(jugador1);
        jugador1.play();
        System.out.println();

        //asociacion
        System.out.println("Asociacion");
        Profesor profesor1 = new Profesor("Simon", "Anilisi de datos");

        Curso curso1 = new Curso("Estructura", "12");
        Curso curso2 = new Curso("Tecnicas", "23");

        profesor1.addCurso(curso1);
        profesor1.addCurso(curso2);
        profesor1.teach();
        curso1.startClass();
        curso2.startClass();
    }
}
