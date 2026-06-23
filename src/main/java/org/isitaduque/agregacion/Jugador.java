package org.isitaduque.agregacion;

public class Jugador {
    private String name;
    private String position;

    public Jugador(String name, String position) {
        this.name = name;
        this.position = position;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPosition() {
        return position;
    }

    public void play(){
        System.out.println("Esta jugando "+ this.name + "En la posicion "+ this.position);
    }
}
