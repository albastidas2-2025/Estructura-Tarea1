package org.example;

import java.util.HashMap;
import java.util.ArrayList;

public class TDAGrafo {

    HashMap<String, ArrayList<String>> adyacencia;

    public TDAGrafo() {
        adyacencia = new HashMap<>();
    }

    public void agregarVertice(String v) {
        if (!adyacencia.containsKey(v)) {
            adyacencia.put(v, new ArrayList<>());
        }
    }

    public void agregarArista(String u, String v) {
        adyacencia.get(u).add(v);
        adyacencia.get(v).add(u); // Grafo no dirigido
    }

    public static void main(String[] args) {

        TDAGrafo g = new TDAGrafo();

        g.agregarVertice("A");
        g.agregarVertice("B");
        g.agregarArista("A", "B");

        System.out.println(g.adyacencia); // {A=[B], B=[A]}
    }
}