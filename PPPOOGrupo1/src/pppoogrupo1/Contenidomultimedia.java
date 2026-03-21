/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pppoogrupo1;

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
        
    
}
