package com.romina.controladores;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController 
public class ControladorPeliculas {


    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();
    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");
        listaPeliculas.put("Big Hero 6", "Don Hall");
    }

    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas() {
        return "Películas disponibles: " + listaPeliculas.keySet().toString();
    }

    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable String nombre) {
        if (listaPeliculas.containsKey(nombre)) {
            String director = listaPeliculas.get(nombre);
            return "Película: " + nombre + " - Director: " + director;
        } else {
            return "La película no se encuentra en nuestra lista.";
        }
    }

    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre) {
        
        List<String> resultados = new ArrayList<>();

        for (Map.Entry<String, String> entrada : listaPeliculas.entrySet()) {
            if (entrada.getValue().equalsIgnoreCase(nombre)) { 
                resultados.add(entrada.getKey());
            }
        }

        if (resultados.isEmpty()) {
            return "No contamos con películas con ese director en nuestra lista.";
        } else {
            return "Películas de " + nombre + ": " + resultados.toString();
        }
    }
}