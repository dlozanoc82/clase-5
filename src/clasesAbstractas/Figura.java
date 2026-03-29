package clasesAbstractas;

import javax.swing.*;

public abstract class Figura {
    private String color;

    public Figura(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    //METODOS CONCRETOS
    public void mostrarInformacion(){
        JOptionPane.showMessageDialog(null, "El color de la figura es: " + getColor());
    }

    //METODOS ABSATRACTOS
    public abstract void calcularArea();

}
