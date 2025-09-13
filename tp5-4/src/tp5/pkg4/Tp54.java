/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg4;

/**
 *
 * @author admin
 */
public class Tp54 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Banco banco = new Banco("Banco Galicia", "27-27345678-9");
        Cliente cliente = new Cliente("Yohanna", "12345678");
        TarjetaDeCredito tarjeta = new TarjetaDeCredito("4567-8901-2345-6789", "12/28", cliente, banco);

        

        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Banco: " + tarjeta.getBanco().getNombre());
        System.out.println("Tarjeta: " + tarjeta.getNumero());
    }
}
    

    
  
