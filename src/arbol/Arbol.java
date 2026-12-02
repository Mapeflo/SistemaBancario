package arbol;

import java.util.LinkedList;
import java.util.Queue;

public class Arbol<T> {
    private NodoArbol<T> raiz;

    public Arbol() {
        this.raiz = null;
    }

    public void setRaiz(NodoArbol<T> raiz) {
        this.raiz = raiz;
    }

    public NodoArbol<T> getRaiz() {
        return raiz;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    // Buscar un nodo por su dato (recorrido en profundidad)
    public NodoArbol<T> buscar(T dato) {
        return buscarRecursivo(raiz, dato);
    }

    private NodoArbol<T> buscarRecursivo(NodoArbol<T> actual, T dato) {
        if (actual == null) return null;
        if (actual.getDato().equals(dato)) return actual;

        for (NodoArbol<T> hijo : actual.getHijos()) {
            NodoArbol<T> encontrado = buscarRecursivo(hijo, dato);
            if (encontrado != null) return encontrado;
        }
        return null;
    }

    // Calcular altura del árbol
    public int altura() {
        return alturaRecursiva(raiz);
    }

    private int alturaRecursiva(NodoArbol<T> nodo) {
        if (nodo == null) return -1;
        int maxAltura = -1;
        for (NodoArbol<T> hijo : nodo.getHijos()) {
            maxAltura = Math.max(maxAltura, alturaRecursiva(hijo));
        }
        return maxAltura + 1;
    }

    // Calcular nivel de un nodo
    public int nivel(NodoArbol<T> nodo) {
        int nivel = 0;
        while (nodo.getPadre() != null) {
            nivel++;
            nodo = nodo.getPadre();
        }
        return nivel;
    }

    // Recorrido por niveles (BFS)
    public void recorridoPorNiveles() {
        if (raiz == null) return;
        Queue<NodoArbol<T>> cola = new LinkedList<>();
        cola.add(raiz);

        while (!cola.isEmpty()) {
            NodoArbol<T> actual = cola.poll();
            System.out.println(actual.getDato());
            cola.addAll(actual.getHijos());
        }
    }

    // Recorrido en profundidad (preorden)
    public void recorridoPreorden() {
        recorridoPreordenRecursivo(raiz);
    }

    private void recorridoPreordenRecursivo(NodoArbol<T> nodo) {
        if (nodo == null) return;
        System.out.println(nodo.getDato());
        for (NodoArbol<T> hijo : nodo.getHijos()) {
            recorridoPreordenRecursivo(hijo);
        }
    }
    public void mostrarJerarquia() {
        mostrarJerarquiaRecursivo(raiz, 0);
    }

    private void mostrarJerarquiaRecursivo(NodoArbol<T> nodo, int nivel) {
        if (nodo == null) return;
        System.out.println("  ".repeat(nivel) + "└── " + nodo.getDato());
        for (NodoArbol<T> hijo : nodo.getHijos()) {
            mostrarJerarquiaRecursivo(hijo, nivel + 1);
        }
    }

    public void consultarHijos(NodoArbol<T> nodo) {
        if (nodo == null || nodo.getHijos().isEmpty()) {
            System.out.println("El nodo no tiene hijos.");
            return;
        }
        System.out.println("Hijos de " + nodo.getDato() + ":");
        for (NodoArbol<T> hijo : nodo.getHijos()) {
            System.out.println("  - " + hijo.getDato());
        }
    }

    public void consultarPadre(NodoArbol<T> nodo) {
        if (nodo == null || nodo.getPadre() == null) {
            System.out.println("El nodo es la raíz o no existe.");
            return;
        }
        System.out.println("Padre: " + nodo.getPadre().getDato());
    }

    public void eliminarNodo(NodoArbol<T> nodo) {
        if (nodo == null || nodo.getPadre() == null) {
            System.out.println("No se puede eliminar la raíz.");
            return;
        }
        if (!nodo.getHijos().isEmpty()) {
            System.out.println("No se puede eliminar un nodo que tiene hijos. Elimine primero los descendientes.");
            return;
        }
        nodo.getPadre().eliminarHijo(nodo);
        System.out.println("Nodo eliminado correctamente.");
    }
}