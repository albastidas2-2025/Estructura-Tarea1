package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class TDALista {

    public static void main(String[] args) {

        Queue<String> cola = new LinkedList<>();

        // Enqueue: agregar al final
        cola.add("Cliente A");
        cola.add("Cliente B");

        // Dequeue: quitar del inicio
        String atendido = cola.poll();
        System.out.println("Atendiendo a: " + atendido); // Cliente A

        System.out.println("Estado de la cola: " + cola); // [Cliente B]
    }
}