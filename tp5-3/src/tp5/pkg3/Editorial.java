/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5.pkg3;

/**
 *
 * @author admin
 */
class Editorial {
    private String nombre;
    private String direccion;
    private Autor autor;           // Asociación unidireccional
    private Editorial editorial;   // Agregación
    
    public Editorial(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
}
    

