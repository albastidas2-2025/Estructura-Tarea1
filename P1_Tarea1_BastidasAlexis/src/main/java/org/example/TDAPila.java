package org.example;

import java.util.Stack;

public class TDAPila {
    public static void main(String[] args) {

        Stack<String> pila = new Stack<>();

        // Push: agregar elementos
        pila.push("Plato 1");
        pila.push("Plato 2");
        pila.push("Plato 3");

        // Pop: quitar el último elemento
        String ultimo = pila.pop();
        System.out.println("Eliminado: " + ultimo); // Salida: Plato 3

        System.out.println("Estado de la pila: " + pila); // [Plato 1, Plato 2]
    }
}

