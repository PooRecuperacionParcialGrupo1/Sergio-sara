/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pppoogrupo1;

import java.util.Objects;

/**
 *
 * @author mario
 */
public abstract class Contenidomultimedia {
    protected String titulo;
    protected int duracionMinutos;
    protected int anioLanzamiento;

    public Contenidomultimedia(String titulo, int duracionMinutos, int anioLanzamiento) {
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
        this.anioLanzamiento = anioLanzamiento;
    }
    public abstract void iniciarReproduccion();
    public String obtenerResumen(){
        return "Titulo"+titulo+"anio de lanzamiento"+anioLanzamiento;
        
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 89 * hash + Objects.hashCode(this.titulo);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Contenidomultimedia other = (Contenidomultimedia) obj;
        return Objects.equals(this.titulo, other.titulo);
    }
        
    
}
