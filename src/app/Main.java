package app;

import gestor.GestorBancario;
import modelo.TipoCliente;
import modelo.TipoProducto;
import java.util.Scanner;

public class Main {
    private static GestorBancario gestor = new GestorBancario();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> registrarCliente();
                case 2 -> registrarCuenta();
                case 3 -> registrarTransferencia();
                case 4 -> mostrarJerarquia();
                case 5 -> mostrarRecorridosArbol();
                case 6 -> ejecutarBFS();
                case 7 -> ejecutarDFS();
                case 8 -> buscarCamino();
                case 9 -> consultarVecinos();
                case 10 -> consultarHijos();
                case 11 -> consultarPadre();
                case 12 -> consultarNivel();
                case 13 -> gestor.mostrarAltura();
                case 14 -> eliminarElemento();
                case 15 -> modificarSaldo();
                case 16 -> verificarConexion();
                case 17 -> consultarGrado();
                case 18 -> eliminarTransferencia();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n===== SISTEMA BANCARIO =====");
        System.out.println("1. Registrar cliente");
        System.out.println("2. Registrar cuenta");
        System.out.println("3. Registrar transferencia");
        System.out.println("4. Mostrar jerarquía del banco");
        System.out.println("5. Mostrar recorridos del árbol");
        System.out.println("6. Ejecutar BFS (desde una cuenta)");
        System.out.println("7. Ejecutar DFS (desde una cuenta)");
        System.out.println("8. Buscar camino entre dos cuentas");
        System.out.println("9. Consultar transferencias de una cuenta");
        System.out.println("10. Consultar hijos de un elemento");
        System.out.println("11. Consultar padre de un elemento");
        System.out.println("12. Consultar nivel de un elemento");
        System.out.println("13. Mostrar altura del árbol");
        System.out.println("14. Eliminar elemento (sin hijos)");
        System.out.println("15. Modificar saldo de una cuenta");
        System.out.println("16. Verificar conexión directa");
        System.out.println("17. Consultar grado de una cuenta");
        System.out.println("18. Eliminar transferencia");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void registrarCliente() {
        System.out.print("Documento: ");
        String doc = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Tipo (1-Personal / 2-Empresarial): ");
        int tipo = scanner.nextInt();
        TipoCliente tipoCliente = (tipo == 1) ? TipoCliente.PERSONAL : TipoCliente.EMPRESARIAL;
        gestor.registrarCliente(doc, nombre, tipoCliente);
        System.out.println("Cliente registrado.");
    }

    private static void registrarCuenta() {
        System.out.print("Número de cuenta: ");
        String numero = scanner.nextLine();
        System.out.print("Tipo (1-Ahorros / 2-Corriente / 3-Crédito / 4-Inversión): ");
        int t = scanner.nextInt();
        scanner.nextLine();
        TipoProducto tipo = TipoProducto.values()[t - 1];
        System.out.print("Saldo inicial: ");
        double saldo = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Documento del cliente: ");
        String doc = scanner.nextLine();
        gestor.registrarCuenta(numero, tipo, saldo, doc);
        System.out.println("Cuenta registrada.");
    }

    private static void registrarTransferencia() {
        System.out.print("Cuenta origen: ");
        String origen = scanner.nextLine();
        System.out.print("Cuenta destino: ");
        String destino = scanner.nextLine();
        System.out.print("Monto: ");
        double monto = scanner.nextDouble();
        scanner.nextLine();
        gestor.registrarTransferencia(origen, destino, monto);
        System.out.println("Transferencia registrada.");
    }

    private static void mostrarJerarquia() {
        System.out.println("\n=== JERARQUÍA DEL BANCO ===");
        gestor.getArbol().mostrarJerarquia();
    }

    private static void mostrarRecorridosArbol() {
        System.out.println("\n--- Recorrido Preorden ---");
        gestor.getArbol().recorridoPreorden();
        System.out.println("\n--- Recorrido por Niveles ---");
        gestor.getArbol().recorridoPorNiveles();
    }

    private static void ejecutarBFS() {
        System.out.print("Cuenta de inicio: ");
        String inicio = scanner.nextLine();
        System.out.println("BFS: " + gestor.getGrafo().bfs(inicio));
    }

    private static void ejecutarDFS() {
        System.out.print("Cuenta de inicio: ");
        String inicio = scanner.nextLine();
        System.out.println("DFS: " + gestor.getGrafo().dfs(inicio));
    }

    private static void buscarCamino() {
        System.out.print("Cuenta origen: ");
        String origen = scanner.nextLine();
        System.out.print("Cuenta destino: ");
        String destino = scanner.nextLine();
        var camino = gestor.getGrafo().caminoMasCorto(origen, destino);
        if (camino != null) {
            System.out.println("Camino encontrado: " + camino);
        } else {
            System.out.println("No existe camino.");
        }
    }

    private static void consultarVecinos() {
        System.out.print("Número de cuenta: ");
        String cuenta = scanner.nextLine();
        System.out.println("Transferencias: " + gestor.getGrafo().obtenerVecinos(cuenta));
    }

    private static void consultarHijos() {
        System.out.print("Ingrese parte del nombre o número: ");
        String texto = scanner.nextLine();
        gestor.consultarHijos(texto);
    }

    private static void consultarPadre() {
        System.out.print("Ingrese parte del nombre o número: ");
        String texto = scanner.nextLine();
        gestor.consultarPadre(texto);
    }

    private static void consultarNivel() {
        System.out.print("Ingrese parte del nombre o número: ");
        String texto = scanner.nextLine();
        gestor.consultarNivel(texto);
    }

    private static void eliminarElemento() {
        System.out.print("Ingrese parte del nombre o número del elemento a eliminar: ");
        String texto = scanner.nextLine();
        gestor.eliminarElemento(texto);
    }

    private static void modificarSaldo() {
        System.out.print("Número de cuenta: ");
        String numero = scanner.nextLine();
        System.out.print("Nuevo saldo: ");
        double saldo = scanner.nextDouble();
        scanner.nextLine();
        gestor.modificarSaldo(numero, saldo);
    }

    private static void verificarConexion() {
        System.out.print("Cuenta origen: ");
        String origen = scanner.nextLine();
        System.out.print("Cuenta destino: ");
        String destino = scanner.nextLine();
        gestor.verificarConexion(origen, destino);
    }

    private static void consultarGrado() {
        System.out.print("Número de cuenta: ");
        String cuenta = scanner.nextLine();
        gestor.consultarGrado(cuenta);
    }

    private static void eliminarTransferencia() {
        System.out.print("Cuenta origen: ");
        String origen = scanner.nextLine();
        System.out.print("Cuenta destino: ");
        String destino = scanner.nextLine();
        gestor.eliminarTransferencia(origen, destino);
    }
}