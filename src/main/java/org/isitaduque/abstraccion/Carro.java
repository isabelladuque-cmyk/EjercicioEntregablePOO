package org.isitaduque.abstraccion;

public class Carro extends Vehiculo {
    private int doors;
    private int tires;
    int ability;

    public Carro( String marca, String modelo, int doors, int tires, int ability) {
        super(marca, modelo);
        this.doors = doors;
        this.tires = tires;
        this.ability = ability;
    }
    public void drive (){
        System.out.println("El carro esta acelerando...");
    }
}
