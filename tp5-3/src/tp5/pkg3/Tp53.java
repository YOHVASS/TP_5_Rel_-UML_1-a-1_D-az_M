/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg3;

/**
 *
 * @author admin
 */
public class Tp53 {

    /**
     * @param args the command line arguments
     */
        public static void main(String[] args) {
        Autor autor = new Autor("Dietrich Schwanitz", "La Cultura");
        Editorial editorial = new Editorial("Taurus", "Luchana, 23, 1a Planta, 28010 Madrid ");
        Libro libro = new Libro("Cultura", "456-455-77-8881-3", autor, editorial);

        System.out.println("Libro: " + libro.getTitulo());
        System.out.println("Autor: " + libro.getAutor().getNombre());
        System.out.println("Editorial: " + libro.getEditorial().getNombre());
    }
}
    
    

