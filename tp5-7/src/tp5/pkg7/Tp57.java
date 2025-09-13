/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg7;

/**
 *
 * @author admin
 */
public class Tp57 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Motor motor = new Motor("Diesel", "MTR-2005-003");
        Conductor conductor = new Conductor("Yohanna", "LIC-987654");
        Vehiculo vehiculo = new Vehiculo("ABC123", "Suzuki GrandVITARA", motor, conductor);

        System.out.println("Conductor: " + vehiculo.getConductor().getNombre());
        System.out.println("Motor: " + vehiculo.getMotor().getTipo());
        System.out.println("Vehículo del conductor: " + conductor.getVehiculo().getModelo());
    }
}
    
