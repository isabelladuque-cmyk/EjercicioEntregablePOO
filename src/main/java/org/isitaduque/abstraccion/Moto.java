package org.isitaduque.abstraccion;

public class Moto extends Vehiculo{
    int cylindercapacity;
    int tires;

    public Moto(String marca, String modelo, int cylindercapacity, int tires) {
        super(marca, modelo);
        this.cylindercapacity = cylindercapacity;
        this.tires = tires;
    }

    public void accelerate(){
        System.out.println("La moto esta acelerando...");
    }
}
