package org.isitaduque.composicion;

public class Habitacion {
    private int num;
    private int size;

    public Habitacion(int num, int size) {
        this.num = num;
        this.size = size;
    }
    public int getNum() {
        return num;
    }
    public int getSize() {
        return size;
    }

    public void turnlight() {
        System.out.println("Encendiendo la luz de la habitacion #" + num);
    }

}
