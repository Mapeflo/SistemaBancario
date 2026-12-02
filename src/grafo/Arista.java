package grafo;

public class Arista {
    private String destino;
    private double monto;

    public Arista(String destino, double monto) {
        this.destino = destino;
        this.monto = monto;
    }

    public String getDestino() { return destino; }
    public double getMonto() { return monto; }

    @Override
    public String toString() {
        return "→ " + destino + " ($" + monto + ")";
    }
}