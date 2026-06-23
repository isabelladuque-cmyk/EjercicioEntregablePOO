package org.isitaduque.asociacion;
import java.util.ArrayList;
import java.util.List;

public class Profesor {
    private String name;
    private String specialty;
    private List<Curso> listaCursos;

    public Profesor(String name, String specialty) {
        this.name = name;
        this.specialty = specialty;
        this.listaCursos = new ArrayList<>();
    }

    public void addCurso(Curso curso) {
        listaCursos.add(curso);
    }

    public void teach() {
        System.out.println("El profesor " + name + " está enseñando.");
    }
}
