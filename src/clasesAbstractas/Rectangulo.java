package clasesAbstractas;

import javax.swing.*;

public class Rectangulo extends Figura{
    private double ancho, alto;

    public Rectangulo(String color, double ancho, double alto) {
        super(color);
        this.ancho = ancho;
        this.alto = alto;
    }

    public double getAncho() {
        return ancho;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public double getAlto() {
        return alto;
    }

    public void setAlto(double alto) {
        this.alto = alto;
    }

    @Override
    public void calcularArea() {
         double area = getAncho()*getAlto();
        JOptionPane.showMessageDialog(null, "El area del rectangulo es: " + area);
    }
}
