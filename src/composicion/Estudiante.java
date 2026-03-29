package composicion;

import javax.swing.*;

public class Estudiante extends Persona {
    //COMPOSICION
    private Curso curso;

    public Estudiante(String nombre, int edad, int dni, Curso curso) {
        super(nombre, edad, dni);
        this.curso = curso;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public void mostrarInformacion(){
        JOptionPane.showMessageDialog(
                null,
                "Datos: " +
                        "\nNombre: " + getNombre() +
                        "\nDNI: " + getDni() +
                        "\nEdad: " + getEdad() +
                        "\nId Curso: " + getCurso().getIdCurso() +
                        "\nNombre del Curso: " + curso.getNombreCurso() +
                        "\nCreditos: " + curso.getCreditos()
        );
    }

}
