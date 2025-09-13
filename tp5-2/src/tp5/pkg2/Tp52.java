/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg2;

/**
 *
 * @author admin
 */
public class Tp52 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Bateria bateria = new Bateria("Litio", 4000);
        Usuario usuario = new Usuario("Yohanna", "12345678");
        Celular celular = new Celular("113456789", "Google", "Pixel Pro", bateria, usuario);

        System.out.println("Usuario: " + celular.getUsuario().getNombre());
        System.out.println("Batería: " + celular.getBateria().getModelo() + " - " + celular.getBateria().getCapacidad() + "mAh");
        System.out.println("Celular del usuario: " + usuario.getCelular().getMarca() + " " + usuario.getCelular().getModelo());
    }
}
    
    

