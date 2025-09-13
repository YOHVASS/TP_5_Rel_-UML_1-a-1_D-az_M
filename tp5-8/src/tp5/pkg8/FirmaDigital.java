/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5.pkg8;

import java.util.Date;

/**
 *
 * @author admin
 */
public class FirmaDigital {
    private String codigoHash;
    private Date fecha;
    private Usuario usuario; // Agregación

    public FirmaDigital(String codigoHash, Date fecha, Usuario usuario) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
        this.usuario = usuario;
    }

    // Getters
    public String getCodigoHash() { return codigoHash; }
    public Date getFecha() { return fecha; }
    public Usuario getUsuario() { return usuario; }
} 
