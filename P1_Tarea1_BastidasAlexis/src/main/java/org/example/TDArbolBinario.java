package org.example;

public class TDArbolBinario {
    int valor;
    TDArbolBinario izquierdo;
    TDArbolBinario derecho;

    public TDArbolBinario(int valor) {
        this.valor = valor;
        this.izquierdo = null;
        this.derecho = null;
    }

    public static void main(String[] args) {

        // Crear la estructura
        TDArbolBinario raiz = new TDArbolBinario(10);
        raiz.izquierdo = new TDArbolBinario(5);
        raiz.derecho = new TDArbolBinario(15);

        System.out.println("Raíz: " + raiz.valor +
                ", Hijo Izq: " + raiz.izquierdo.valor);
    }
}
