package gestor;

import arbol.Arbol;
import arbol.NodoArbol;
import grafo.Grafo;
import modelo.Cliente;
import modelo.Cuenta;
import modelo.TipoCliente;
import modelo.TipoProducto;

import java.util.List;

public class GestorBancario {
    private Arbol<Object> arbol;
    private Grafo grafo;

    public GestorBancario() {
        this.arbol = new Arbol<>();
        this.grafo = new Grafo();
        inicializarDatos();
    }

    private void inicializarDatos() {
        // Raíz
        NodoArbol<Object> raiz = new NodoArbol<>("Banco Central");
        arbol.setRaiz(raiz);

        // Tipos de cliente
        NodoArbol<Object> personales = new NodoArbol<>("Clientes Personales");
        NodoArbol<Object> empresariales = new NodoArbol<>("Clientes Empresariales");
        raiz.agregarHijo(personales);
        raiz.agregarHijo(empresariales);

        // Luego se cargaran más datos de ejemplo
    }

    public void registrarCliente(String documento, String nombre, TipoCliente tipo) {
        Cliente cliente = new Cliente(documento, nombre, tipo);
        NodoArbol<Object> nodoTipo = (tipo == TipoCliente.PERSONAL)
                ? buscarNodoPorTexto("Clientes Personales")
                : buscarNodoPorTexto("Clientes Empresariales");

        if (nodoTipo != null) {
            NodoArbol<Object> nodoCliente = new NodoArbol<>(cliente);
            nodoTipo.agregarHijo(nodoCliente);
        }
    }

    public void registrarCuenta(String numero, TipoProducto tipo, double saldo, String documentoCliente) {
        Cuenta cuenta = new Cuenta(numero, tipo, saldo, documentoCliente);
        NodoArbol<Object> nodoCliente = buscarCliente(documentoCliente);

        if (nodoCliente != null) {
            NodoArbol<Object> nodoCuenta = new NodoArbol<>(cuenta);
            nodoCliente.agregarHijo(nodoCuenta);
            grafo.agregarVertice(numero); // Integración: la cuenta también es vértice
        }
    }

    public void registrarTransferencia(String origen, String destino, double monto) {
        grafo.agregarArista(origen, destino, monto);
    }

    private NodoArbol<Object> buscarNodoPorTexto(String texto) {
        return buscarRecursivo(arbol.getRaiz(), texto);
    }

    private NodoArbol<Object> buscarCliente(String documento) {
        return buscarClienteRecursivo(arbol.getRaiz(), documento);
    }

    private NodoArbol<Object> buscarRecursivo(NodoArbol<Object> nodo, String texto) {
        if (nodo == null) return null;
        if (nodo.getDato().toString().contains(texto)) return nodo;
        for (NodoArbol<Object> hijo : nodo.getHijos()) {
            NodoArbol<Object> encontrado = buscarRecursivo(hijo, texto);
            if (encontrado != null) return encontrado;
        }
        return null;
    }

    private NodoArbol<Object> buscarClienteRecursivo(NodoArbol<Object> nodo, String documento) {
        if (nodo == null) return null;
        if (nodo.getDato() instanceof Cliente c && c.getDocumento().equals(documento)) {
            return nodo;
        }
        for (NodoArbol<Object> hijo : nodo.getHijos()) {
            NodoArbol<Object> encontrado = buscarClienteRecursivo(hijo, documento);
            if (encontrado != null) return encontrado;
        }
        return null;
    }

    public Arbol<Object> getArbol() { return arbol; }
    public Grafo getGrafo() { return grafo; }
}