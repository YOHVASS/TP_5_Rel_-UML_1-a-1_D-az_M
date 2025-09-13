/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg13;

/**
 *
 * @author admin
 */
public class Tp513 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Proyecto proyecto = new Proyecto("Planeta Solitario", 50);
        EditorVideo editor = new EditorVideo();

        editor.exportar("MP4", proyecto);
    }
    
    
}
