package org.isitaduque.abstraccion;

public abstract class Vehiculo {

    private String marca;
    private String modelo;

    public Vehiculo( String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void start(){
        System.out.println("Vehiculo esta encendido...");
    }

    public void turnOff(){
        System.out.println("Vehiculo esta apagado...");
    }
}
