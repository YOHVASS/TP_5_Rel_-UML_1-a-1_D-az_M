/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg12;

/**
 *
 * @author admin
 */
public class Tp512 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Contribuyente titular = new Contribuyente("Yohanna Vass", "27-12345678-9");
        Impuesto impuesto = new Impuesto(7950.75, titular);
        Calculadora calc = new Calculadora();

        calc.calcular(impuesto);
    }
}