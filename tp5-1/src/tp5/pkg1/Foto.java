/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5.pkg1;

/**
 *
 * @author admin
 */
class Foto {
     private String imagen;
    private String formato;
    private pasaporte pas;

    public Foto(String imagen, String formato) {
        this.imagen = imagen;
        this.formato = formato;
    }

    public String getImagen() { return imagen; }
    public String getFormato() { return formato; }

    private static class pasaporte {

        public pasaporte() {
        }
    }
}
    

