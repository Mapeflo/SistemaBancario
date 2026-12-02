package modelo;

public class Cliente {
    private String documento;
    private String nombre;
    private TipoCliente tipo;

    public Cliente(String documento, String nombre, TipoCliente tipo) {
        this.documento = documento;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public String getDocumento() { return documento; }
    public String getNombre() { return nombre; }
    public TipoCliente getTipo() { return tipo; }

    @Override
    public String toString() {
        return "Cliente: " + nombre + " (" + documento + ") - " + tipo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return documento.equals(cliente.documento);
    }

    @Override
    public int hashCode() {
        return documento.hashCode();
    }
}