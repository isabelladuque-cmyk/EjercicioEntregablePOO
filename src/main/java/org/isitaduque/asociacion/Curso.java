package org.isitaduque.asociacion;

public class Curso {

    private String name;
    private String code;

    public Curso(String name, String code) {
        this.name = name;
            this.code = code;
    }
    public void startClass() {
            System.out.println("El curso " + name + " ha iniciado.");
        }
}

