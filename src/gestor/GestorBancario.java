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

        // Clientes Personales
        registrarClienteInterno("1001", "Ana García", TipoCliente.PERSONAL);
        registrarClienteInterno("1002", "Carlos Pérez", TipoCliente.PERSONAL);
        registrarClienteInterno("1003", "Laura Martínez", TipoCliente.PERSONAL);
        registrarClienteInterno("1004", "Miguel Torres", TipoCliente.PERSONAL);

        // Clientes Empresariales
        registrarClienteInterno("2001", "Tech Solutions SAS", TipoCliente.EMPRESARIAL);
        registrarClienteInterno("2002", "Comercial del Norte", TipoCliente.EMPRESARIAL);
        registrarClienteInterno("2003", "Inversiones ABC", TipoCliente.EMPRESARIAL);

        // Cuentas (ejemplos)
        registrarCuentaInterna("AH-001", TipoProducto.AHORROS, 2500000, "1001");
        registrarCuentaInterna("CC-001", TipoProducto.CORRIENTE, 1800000, "1001");
        registrarCuentaInterna("AH-002", TipoProducto.AHORROS, 3200000, "1002");
        registrarCuentaInterna("CC-002", TipoProducto.CORRIENTE, 950000, "1003");
        registrarCuentaInterna("CR-001", TipoProducto.CREDITO, 5000000, "1004");
        registrarCuentaInterna("CCE-001", TipoProducto.CORRIENTE, 15000000, "2001");
        registrarCuentaInterna("INV-001", TipoProducto.INVERSION, 8000000, "2002");
        registrarCuentaInterna("CCE-002", TipoProducto.CORRIENTE, 12000000, "2003");
        registrarCuentaInterna("AH-003", TipoProducto.AHORROS, 4100000, "1002");
        registrarCuentaInterna("CC-003", TipoProducto.CORRIENTE, 2200000, "1004");
        registrarCuentaInterna("CR-002", TipoProducto.CREDITO, 3000000, "1003");
        registrarCuentaInterna("INV-002", TipoProducto.INVERSION, 6500000, "2001");

        // Transferencias de ejemplo (grafo)
        registrarTransferencia("AH-001", "CC-001", 150000);
        registrarTransferencia("CC-001", "AH-002", 80000);
        registrarTransferencia("AH-002", "CC-002", 200000);
        registrarTransferencia("CCE-001", "INV-001", 500000);
        registrarTransferencia("INV-001", "CCE-002", 300000);
        registrarTransferencia("CC-002", "CR-001", 100000);
        registrarTransferencia("AH-003", "CC-003", 250000);
        registrarTransferencia("CC-003", "CR-002", 75000);
        registrarTransferencia("CR-001", "AH-001", 120000);
        registrarTransferencia("CCE-002", "CCE-001", 400000);
        registrarTransferencia("AH-001", "AH-002", 90000);
        registrarTransferencia("CC-001", "CC-003", 110000);
        registrarTransferencia("INV-002", "CCE-001", 600000);
        registrarTransferencia("CR-002", "AH-003", 180000);
        registrarTransferencia("CC-002", "AH-001", 95000);
        registrarTransferencia("CCE-001", "CC-001", 350000);
        registrarTransferencia("AH-002", "INV-001", 220000);
        registrarTransferencia("CC-003", "CCE-002", 140000);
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

    private void registrarClienteInterno(String documento, String nombre, TipoCliente tipo) {
        Cliente cliente = new Cliente(documento, nombre, tipo);
        NodoArbol<Object> nodoTipo = (tipo == TipoCliente.PERSONAL)
                ? buscarNodoPorTexto("Clientes Personales")
                : buscarNodoPorTexto("Clientes Empresariales");
        if (nodoTipo != null) {
            nodoTipo.agregarHijo(new NodoArbol<>(cliente));
        }
    }

    private void registrarCuentaInterna(String numero, TipoProducto tipo, double saldo, String documentoCliente) {
        Cuenta cuenta = new Cuenta(numero, tipo, saldo, documentoCliente);
        NodoArbol<Object> nodoCliente = buscarCliente(documentoCliente);
        if (nodoCliente != null) {
            nodoCliente.agregarHijo(new NodoArbol<>(cuenta));
            grafo.agregarVertice(numero);
        }
    }

    public void consultarHijos(String texto) {
        NodoArbol<Object> nodo = buscarNodoPorTexto(texto);
        if (nodo != null) {
            arbol.consultarHijos(nodo);
        } else {
            System.out.println("No se encontró el elemento.");
        }
    }

    public void consultarPadre(String texto) {
        NodoArbol<Object> nodo = buscarNodoPorTexto(texto);
        if (nodo != null) {
            arbol.consultarPadre(nodo);
        } else {
            System.out.println("No se encontró el elemento.");
        }
    }

    public void consultarNivel(String texto) {
        NodoArbol<Object> nodo = buscarNodoPorTexto(texto);
        if (nodo != null) {
            System.out.println("Nivel: " + arbol.nivel(nodo));
        } else {
            System.out.println("No se encontró el elemento.");
        }
    }

    public void mostrarAltura() {
        System.out.println("Altura del árbol: " + arbol.altura());
    }

    public void eliminarElemento(String texto) {
        NodoArbol<Object> nodo = buscarNodoPorTexto(texto);
        if (nodo != null) {
            arbol.eliminarNodo(nodo);
        } else {
            System.out.println("No se encontró el elemento.");
        }
    }

    public void modificarSaldo(String numeroCuenta, double nuevoSaldo) {
        NodoArbol<Object> nodo = buscarCuenta(numeroCuenta);
        if (nodo != null && nodo.getDato() instanceof Cuenta cuenta) {
            cuenta.setSaldo(nuevoSaldo);
            System.out.println("Saldo actualizado.");
        } else {
            System.out.println("Cuenta no encontrada.");
        }
    }

    private NodoArbol<Object> buscarCuenta(String numero) {
        return buscarCuentaRecursivo(arbol.getRaiz(), numero);
    }

    private NodoArbol<Object> buscarCuentaRecursivo(NodoArbol<Object> nodo, String numero) {
        if (nodo == null) return null;
        if (nodo.getDato() instanceof Cuenta c && c.getNumero().equals(numero)) {
            return nodo;
        }
        for (NodoArbol<Object> hijo : nodo.getHijos()) {
            NodoArbol<Object> encontrado = buscarCuentaRecursivo(hijo, numero);
            if (encontrado != null) return encontrado;
        }
        return null;
    }

    public void verificarConexion(String origen, String destino) {
        if (grafo.existeConexion(origen, destino)) {
            System.out.println("Sí existe transferencia directa de " + origen + " a " + destino);
        } else {
            System.out.println("No existe transferencia directa.");
        }
    }

    public void consultarGrado(String cuenta) {
        System.out.println("Grado de salida de " + cuenta + ": " + grafo.gradoSalida(cuenta));
    }

    public void eliminarTransferencia(String origen, String destino) {
        if (grafo.eliminarAristaPublica(origen, destino)) {
            System.out.println("Transferencia eliminada.");
        } else {
            System.out.println("No se encontró la transferencia.");
        }
    }
}