/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg1;

/**
 *
 * @author admin
 */
public class Tp51 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Foto foto = new Foto("foto.jpg", "JPEG");
        Titular titular = new Titular("Yohanna", "12345678");
        Pasaporte pasaporte = new Pasaporte("AR-1980-454545", "12-09-2025", foto, titular);

        System.out.println("Titular: " + pasaporte.getTitular().getNombre());
        System.out.println("Foto: " + pasaporte.getFoto().getImagen());
        System.out.println("Pasaporte del titular: " + titular.getPasaporte().getNumero());
    }
}
    
    

