package org.isitaduque.agregacion;
import java.util.List;
import java.util.ArrayList;

public class Equipo {
    private String nameclub;
    private String city;
    private List<Jugador> listajugadores;

    public Equipo(String nameclub, String city) {
        this.nameclub = nameclub;
        this.city = city;
        this.listajugadores = new ArrayList<>();
    }

    public void addPlayer(Jugador jugador) {
        listajugadores.add(jugador);
        System.out.println("Añadiendo el jugador..." + jugador.getName()+" al equipo"+this.nameclub);
    }
}
