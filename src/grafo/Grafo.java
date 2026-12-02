package grafo;

import java.util.*;

public class Grafo {
    private Map<String, List<Arista>> adyacencias;

    public Grafo() {
        this.adyacencias = new HashMap<>();
    }

    public void agregarVertice(String cuenta) {
        adyacencias.putIfAbsent(cuenta, new ArrayList<>());
    }

    public void agregarArista(String origen, String destino, double monto) {
        agregarVertice(origen);
        agregarVertice(destino);
        adyacencias.get(origen).add(new Arista(destino, monto));
    }

    public void eliminarArista(String origen, String destino) {
        if (adyacencias.containsKey(origen)) {
            adyacencias.get(origen).removeIf(a -> a.getDestino().equals(destino));
        }
    }

    public List<Arista> obtenerVecinos(String cuenta) {
        return adyacencias.getOrDefault(cuenta, new ArrayList<>());
    }

    public boolean existeConexion(String origen, String destino) {
        return obtenerVecinos(origen).stream()
                .anyMatch(a -> a.getDestino().equals(destino));
    }

    public Set<String> obtenerVertices() {
        return adyacencias.keySet();
    }

    // BFS
    public List<String> bfs(String inicio) {
        List<String> resultado = new ArrayList<>();
        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();

        cola.add(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            resultado.add(actual);

            for (Arista arista : obtenerVecinos(actual)) {
                if (!visitados.contains(arista.getDestino())) {
                    visitados.add(arista.getDestino());
                    cola.add(arista.getDestino());
                }
            }
        }
        return resultado;
    }

    // DFS
    public List<String> dfs(String inicio) {
        List<String> resultado = new ArrayList<>();
        Set<String> visitados = new HashSet<>();
        dfsRecursivo(inicio, visitados, resultado);
        return resultado;
    }

    private void dfsRecursivo(String actual, Set<String> visitados, List<String> resultado) {
        visitados.add(actual);
        resultado.add(actual);

        for (Arista arista : obtenerVecinos(actual)) {
            if (!visitados.contains(arista.getDestino())) {
                dfsRecursivo(arista.getDestino(), visitados, resultado);
            }
        }
    }

    // Camino más corto (por número de saltos) usando BFS
    public List<String> caminoMasCorto(String origen, String destino) {
        if (!adyacencias.containsKey(origen) || !adyacencias.containsKey(destino)) {
            return null;
        }

        Queue<List<String>> cola = new LinkedList<>();
        Set<String> visitados = new HashSet<>();

        List<String> caminoInicial = new ArrayList<>();
        caminoInicial.add(origen);
        cola.add(caminoInicial);
        visitados.add(origen);

        while (!cola.isEmpty()) {
            List<String> camino = cola.poll();
            String ultimo = camino.get(camino.size() - 1);

            if (ultimo.equals(destino)) {
                return camino;
            }

            for (Arista arista : obtenerVecinos(ultimo)) {
                if (!visitados.contains(arista.getDestino())) {
                    visitados.add(arista.getDestino());
                    List<String> nuevoCamino = new ArrayList<>(camino);
                    nuevoCamino.add(arista.getDestino());
                    cola.add(nuevoCamino);
                }
            }
        }
        return null;
    }
    public int gradoSalida(String cuenta) {
        return obtenerVecinos(cuenta).size();
    }

    public boolean eliminarAristaPublica(String origen, String destino) {
        if (!adyacencias.containsKey(origen)) return false;
        return adyacencias.get(origen).removeIf(a -> a.getDestino().equals(destino));
    }
}