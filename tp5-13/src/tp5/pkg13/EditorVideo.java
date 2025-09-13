/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5.pkg13;

/**
 *
 * @author admin
 */
class EditorVideo {
    public void exportar(String formato, Proyecto proyecto) {
        Render render = new Render(formato, proyecto); // creado dentro del método

        
        System.out.println("Nombre del proyecto: " + render.getProyecto().getNombre());
        System.out.println("Duración: " + render.getProyecto().getDuracionMin() + " minutos");
        System.out.println("Formato de exportación: " + render.getFormato());
    }
 
}
