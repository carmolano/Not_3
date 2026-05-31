package modelo;

import java.util.Objects;

public class TramiteNotarial {

    private String numeroTramite;
    private String cliente;
    private String tipoTramite;
    private String descripcion;
    private String estado;

    public TramiteNotarial(String numeroTramite, String cliente, String tipoTramite, String descripcion, String estado) {
        this.numeroTramite = numeroTramite;
        this.cliente = cliente;
        this.tipoTramite = tipoTramite;
        this.descripcion = descripcion;
        this.estado = estado;

    }
    public String getNumeroTramite() { return numeroTramite; }
    public void setNumeroTramite(String numeroTramite) { this.numeroTramite = numeroTramite; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public String getTipoTramite() { return tipoTramite; }
    public void setTipoTramite(String tipoTramite) { this.tipoTramite = tipoTramite; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TramiteNotarial that = (TramiteNotarial) o;
        return Objects.equals(numeroTramite, that.numeroTramite);

    }

    @Override
    public int hashCode() {

        return Objects.hash(numeroTramite);
    }

    @Override
    public String toString() {
        return "Tramite [" + numeroTramite + "] - Cliente: " + cliente +
                " | Tipo: " + tipoTramite + " | Estado: " + estado;
    }
}
