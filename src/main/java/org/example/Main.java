package org.example;
import org.example.abstraccion.Carro;
import org.example.abstraccion.Vehiculo;
import org.example.abstraccion.Moto;
import org.example.agregacion.Equipo;
import org.example.agregacion.Jugador;
import org.example.composicion.Casa;
import org.example.composicion.Habitacion;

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

        //Abstracción
        System.out.println("Abstraccion");
        Carro miCarro = new Carro("Toyota", "Corolla", 4, 4, 5);
        miCarro.start();
        miCarro.drive();
        System.out.println();
        Moto miMoto = new Moto("Yamaha", "R1", 1000, 2);
        miMoto.start();
        miMoto.accelerate();
        miMoto.turnOff();
    }

}
