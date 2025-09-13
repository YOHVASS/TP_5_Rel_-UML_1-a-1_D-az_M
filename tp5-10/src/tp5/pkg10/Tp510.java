/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg10;

/**
 *
 * @author admin
 */
public class Tp510 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ClaveSeguridad clave = new ClaveSeguridad("X0X0", new Date());
        Titular titular = new Titular("Yohanna Vass", "12345678");
        CuentaBancaria cuenta = new CuentaBancaria("00000006789", 300000.00, clave, titular);

        System.out.println("Cuenta Bancaria");
        System.out.println("Titular: " + cuenta.getTitular().getNombre());
        System.out.println("DNI: " + cuenta.getTitular().getDni());
        System.out.println("CBU: " + cuenta.getCbu());
        System.out.println("Saldo: $" + cuenta.getSaldo());
        System.out.println("Clave: " + cuenta.getClave().getCodigo());
        System.out.println("Última modificación: " + cuenta.getClave().getUltimaModificacion());
    }
}
    
