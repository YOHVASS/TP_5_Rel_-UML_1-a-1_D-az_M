/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg6;

/**
 *
 * @author admin
 */
public class Tp56 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Yohanna", "11-2345-6789");
        Mesa mesa = new Mesa(5, 4);
        Reserva reserva = new Reserva("2025-09-15", "20:30", cliente, mesa);

        System.out.println("Reserva para: " + reserva.getCliente().getNombre());
        System.out.println("Mesa número: " + reserva.getMesa().getNumero());
        System.out.println("Fecha: " + reserva.getFecha() + " - Hora: " + reserva.getHora());
    }
    
}
