/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pppoogrupo1;

/**
 *
 * @author mario
 */
public class Pelicula extends Contenidomultimedia{    
    protected String director;
    public Pelicula(String titulo, int duracionMinutos, int anioLanzamiento,String director) {
        super(titulo, duracionMinutos, anioLanzamiento);
        this.director = director;
    }
    @Override
    public void iniciarReproduccion() {
        System.out.println("reproduciendo");
    }
    public void ConfigurarVisualizacion(){
        System.out.println("reproduciendo en alta calidad: ");
    }
    public void ConfigurarVisualizacion(String artCalidad){
        System.out.println("reproduciendo en alta calidad: "+artCalidad);
    }
    public void ConfigurarVisualizacion(String calidad, String idiomasubtitulos){
        System.out.println("reproduciendo en alta calidad: "+calidad+"con subtitulos en: "+idiomasubtitulos);
    }
}
