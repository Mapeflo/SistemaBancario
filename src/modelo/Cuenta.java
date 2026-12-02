package modelo;

public class Cuenta {
    private String numero;
    private TipoProducto tipo;
    private double saldo;
    private String documentoCliente;

    public Cuenta(String numero, TipoProducto tipo, double saldo, String documentoCliente) {
        this.numero = numero;
        this.tipo = tipo;
        this.saldo = saldo;
        this.documentoCliente = documentoCliente;
    }

    public String getNumero() { return numero; }
    public TipoProducto getTipo() { return tipo; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public String getDocumentoCliente() { return documentoCliente; }

    @Override
    public String toString() {
        return "Cuenta " + numero + " (" + tipo + ") - Saldo: $" + saldo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cuenta cuenta = (Cuenta) o;
        return numero.equals(cuenta.numero);
    }

    @Override
    public int hashCode() {
        return numero.hashCode();
    }
}