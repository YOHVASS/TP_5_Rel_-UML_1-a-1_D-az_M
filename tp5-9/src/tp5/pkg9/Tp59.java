/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg9;

import java.util.Date;

/**
 *
 * @author admin
 */
public class Tp59 {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        Paciente paciente = new Paciente("Yohana Vass", "OSDE");
        Profesional profesional = new Profesional("Dr. Pérez", "Odontología");
        CitaMedica cita = new CitaMedica(new Date(), "15:00", paciente, profesional);

        System.out.println("Cita Médica");
        System.out.println("Paciente: " + cita.getPaciente().getNombre());
        System.out.println("Obra Social: " + cita.getPaciente().getObraSocial());
        System.out.println("Profesional: " + cita.getProfesional().getNombre());
        System.out.println("Especialidad: " + cita.getProfesional().getEspecialidad());
        System.out.println("Fecha: " + cita.getFecha());
        System.out.println("Hora: " + cita.getHora());
    }
}
    
