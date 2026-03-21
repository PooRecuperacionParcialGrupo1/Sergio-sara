/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pppoogrupo1;

import java.util.ArrayList;
public class AppStreaming {

    
    public static void main(String[] args) {
        ArrayList <Pelicula> peliculas = new ArrayList<>();
        ArrayList <Podcast> podcast = new ArrayList<>();
        Pelicula p1 = new Pelicula("toy Story",122,2026,"adriana");
        Pelicula p2 = new Pelicula("zootopia",133,2026,"sara");
        Pelicula p3 = new Pelicula("zootopia",3,2026,"donald");
        Pelicula p4 = new Pelicula("scream 7",145,2026,"sergio");
        Podcast po1 = new Podcast ("hola",60,2024,"albeiro");
        Podcast po2 = new Podcast ("administracion",30,2024,"checho");
        Podcast po3 = new Podcast ("superacion",20,2006,"chacha");
        Podcast po4 = new Podcast ("dieta",50,2002,"argemiro");
        //agrego a un arreglo temporal para poder comparar
        ArrayList <Pelicula> borrador = new ArrayList<>();
        borrador.add(p1);
        borrador.add(p2);
        borrador.add(p3);
        borrador.add(p4);
        ArrayList <Podcast> borradorPOD = new ArrayList<>();
        borradorPOD.add(po1);
        borradorPOD.add(po2);
        borradorPOD.add(po3);
        borradorPOD.add(po4);
        for (Podcast p : borradorPOD){
            if(!podcast.contains(p)){
                podcast.add(p);
                System.out.println("podcast guardado: "+ p.titulo);
            }else{
                System.out.println("el Podcast"+p.titulo+"ya existe");
            }
        }for (Pelicula p: borrador){
            if(!peliculas.contains(p)){
                peliculas.add(p);
                System.out.println("pelicula guardada"+p.titulo);
            }else{
                System.out.println("la pelicula"+ p.titulo+"ya existe");
            }
        }for (Pelicula p: peliculas){
            p.ConfigurarVisualizacion();
            p.ConfigurarVisualizacion("4k");
            p.ConfigurarVisualizacion("HD","español");
        }
        
    }   
    
    
}
