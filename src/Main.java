import clasesAbstractas.Figura;
import clasesAbstractas.Rectangulo;
import composicion.Curso;
import composicion.Estudiante;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        Rectangulo rectangulo = new Rectangulo("Amarillo", 10,20);

        rectangulo.mostrarInformacion();
        rectangulo.calcularArea();


        /*
        String nombreCurso = JOptionPane.showInputDialog("Ingrese el Nombre del Curso");
        int creditos = Integer.parseInt(JOptionPane.showInputDialog("Ingrese los creditos del curso"));
        int idCurso = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el id del curso"));

        Curso curso = new Curso(nombreCurso, creditos, idCurso);

        Estudiante estudiante = new Estudiante("Felipe", 20, 1111118822, curso);

        estudiante.mostrarInformacion();
        */


    }
}