/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg5;

/**
 *
 * @author admin
 */
public class Tp55 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        PlacaMadre placa = new PlacaMadre("MSI KATANA", "B14 WGK-016US");
        Propietario propietario = new Propietario("Yohanna", "987654321");
        Computadora pc = new Computadora("MSI", "MS-2025-413", placa, propietario);

        System.out.println("Propietario: " + pc.getPropietario().getNombre());
        System.out.println("Placa madre: " + pc.getPlacaMadre().getModelo());
        System.out.println("Computadora del propietario: " + propietario.getComputadora().getMarca());
    }
}
  
