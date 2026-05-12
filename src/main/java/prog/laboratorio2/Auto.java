/*

 */
package prog.laboratorio2;

import javax.swing.JOptionPane;

/**
 *
 * @author Alumno
 */
public class Auto {

    private String marca;
    private String modelo;
    private String color;
    Motor motor;
    private double precio;

    public Auto(String marca, String modelo, String color, Motor motor, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.precio = precio;
        this.motor = motor;

    }

public void avanzar(int km){

    if (motor.requiereCambioAceite(km + motor.getKilometrosRecorridos())) {

        String msj = "El auto necesita cambio de aceite";

        final javax.swing.JFrame buscador = new javax.swing.JFrame();
        buscador.setAlwaysOnTop(true);

        JOptionPane.showMessageDialog(buscador,msj,"AVISO",JOptionPane.ERROR_MESSAGE);

    } else {

        motor.setKilometrosRecorridos(km + motor.getKilometrosRecorridos());

        String msj ="Avanzaste " + km + " km!\n" + "Kilometraje actualizado: " + motor.getKilometrosRecorridos() + " km";
        final javax.swing.JFrame buscador = new javax.swing.JFrame();
        buscador.setAlwaysOnTop(true);
        JOptionPane.showMessageDialog(buscador,msj,"RECORRIDO",JOptionPane.INFORMATION_MESSAGE);

    }
}

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getColor() {
        return color;
    }

    public double getPrecio() {
        return precio;
    }

}
