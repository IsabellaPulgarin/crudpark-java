package model;

import java.time.LocalDateTime;

public class Tarifa {
    private int id;
    private String nombre;
    private Float valorBaseHora;
    private double valorAdicionalFraccion;
    private Double topeDiario; // puede ser null
    private int tiempoGraciaMinutos;
    private boolean activa;
    private LocalDateTime fechaCreacion;

    public Tarifa() {}

    public Tarifa(int id, String nombre, float valorBaseHora, double valorAdicionalFraccion,
                  Double topeDiario, int tiempoGraciaMinutos, boolean activa, LocalDateTime fechaCreacion) {
        this.id = id;
        this.nombre = nombre;
        this.valorBaseHora = valorBaseHora;
        this.valorAdicionalFraccion = valorAdicionalFraccion;
        this.topeDiario = topeDiario;
        this.tiempoGraciaMinutos = tiempoGraciaMinutos;
        this.activa = activa;
        this.fechaCreacion = fechaCreacion;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Float getValorBaseHora() { return valorBaseHora; }
    public void setValorBaseHora(Float valorBaseHora) { this.valorBaseHora = valorBaseHora; }

    public double getValorAdicionalFraccion() { return valorAdicionalFraccion; }
    public void setValorAdicionalFraccion(double valorAdicionalFraccion) { this.valorAdicionalFraccion = valorAdicionalFraccion; }

    public Double getTopeDiario() { return topeDiario; }
    public void setTopeDiario(Double topeDiario) { this.topeDiario = topeDiario; }

    public int getTiempoGraciaMinutos() { return tiempoGraciaMinutos; }
    public void setTiempoGraciaMinutos(int tiempoGraciaMinutos) { this.tiempoGraciaMinutos = tiempoGraciaMinutos; }

    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    @Override
    public String toString() {
        return nombre + " - $" + valorBaseHora + "/h";
    }
}

