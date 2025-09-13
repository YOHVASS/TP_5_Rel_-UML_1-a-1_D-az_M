/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp5.pkg8;

import java.util.Date;

/**
 *
 * @author admin
 */
public class Tp58 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Yohanna", "yohanna@email.com");
        FirmaDigital firma = new FirmaDigital("ABC123PRPR", new Date(), usuario);
        Documento doc = new Documento("Informe Final", "Contenido del informe...", firma);

        System.out.println("Documento: " + doc.getTitulo());
        System.out.println("Firmado por: " + doc.getFirmaDigital().getUsuario().getNombre());
    }
}
