package org.isitaduque.composicion;

public class Casa {
    private String adress;
    private String color;
    private Habitacion habitacion;

    public Casa(String adress, String color,  Habitacion habitacion) {
        this.adress = adress;
        this.color = color;
        this.habitacion = habitacion;
    }
    public void openDoor() {
        System.out.println("Abriendo la puerta de la dirección: " + adress);
    }

    public void showInformation() {
        System.out.println("Direccion : " + adress);
        System.out.println("Color de la fachada : " + color);
        System.out.println("Numero de su habitacion : " + this.habitacion.getNum());
        System.out.println("Tamaño de su habitacion: "+ this.habitacion.getSize());
    }

}
