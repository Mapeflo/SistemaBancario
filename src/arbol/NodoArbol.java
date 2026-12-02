package arbol;

import java.util.ArrayList;
import java.util.List;

public class NodoArbol<T> {
    private T dato;
    private NodoArbol<T> padre;
    private List<NodoArbol<T>> hijos;

    public NodoArbol(T dato) {
        this.dato = dato;
        this.hijos = new ArrayList<>();
        this.padre = null;
    }

    public void agregarHijo(NodoArbol<T> hijo) {
        hijo.setPadre(this);
        this.hijos.add(hijo);
    }

    public boolean eliminarHijo(NodoArbol<T> hijo) {
        return this.hijos.remove(hijo);
    }

    public T getDato() { return dato; }
    public void setDato(T dato) { this.dato = dato; }
    public NodoArbol<T> getPadre() { return padre; }
    public void setPadre(NodoArbol<T> padre) { this.padre = padre; }
    public List<NodoArbol<T>> getHijos() { return hijos; }

    public boolean esHoja() {
        return hijos.isEmpty();
    }

    @Override
    public String toString() {
        return dato.toString();
    }
}