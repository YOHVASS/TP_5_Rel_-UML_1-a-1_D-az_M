/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5.pkg12;

/**
 *
 * @author admin
 */
class Calculadora {
    
    public void calcular(Impuesto impuesto) {
        System.out.println("Calculando impuesto...");
        System.out.println("Monto: $" + impuesto.getMonto());

        
        Contribuyente nuevo = new Contribuyente("Yohanna Vass", "27-12345678-9");

        System.out.println("Contribuyente generado:");
        System.out.println("Nombre: " + nuevo.getNombre());
        System.out.println("CUIL: " + nuevo.getCuil());
    }
}

