package model;

import java.time.LocalDateTime;

public class Pago {
    private Integer id;
    private Integer ticketId;
    private float montoCobrado;
    private String metodoPago;
    private int tiempoEstadiaMinutos;
    private Integer tarifaAplicadaId;
    private LocalDateTime fechaHoraPago;
    private Integer operadorId;

    // Constructor vacío
    public Pago() {}

    // Constructor completo (opcional)
    public Pago(Integer id, Integer ticketId, float montoCobrado, String metodoPago,
                int tiempoEstadiaMinutos, Integer tarifaAplicadaId,
                LocalDateTime fechaHoraPago, Integer operadorId) {
        this.id = id;
        this.ticketId = ticketId;
        this.montoCobrado = montoCobrado;
        this.metodoPago = metodoPago;
        this.tiempoEstadiaMinutos = tiempoEstadiaMinutos;
        this.tarifaAplicadaId = tarifaAplicadaId;
        this.fechaHoraPago = fechaHoraPago;
        this.operadorId = operadorId;
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public float getMontoCobrado() {
        return montoCobrado;
    }

    public void setMontoCobrado(float montoCobrado) {
        this.montoCobrado = montoCobrado;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public int getTiempoEstadiaMinutos() {
        return tiempoEstadiaMinutos;
    }

    public void setTiempoEstadiaMinutos(int tiempoEstadiaMinutos) {
        this.tiempoEstadiaMinutos = tiempoEstadiaMinutos;
    }

    public Integer getTarifaAplicadaId() {
        return tarifaAplicadaId;
    }

    public void setTarifaAplicadaId(Integer tarifaAplicadaId) {
        this.tarifaAplicadaId = tarifaAplicadaId;
    }

    public LocalDateTime getFechaHoraPago() {
        return fechaHoraPago;
    }

    public void setFechaHoraPago(LocalDateTime fechaHoraPago) {
        this.fechaHoraPago = fechaHoraPago;
    }

    public Integer getOperadorId() {
        return operadorId;
    }

    public void setOperadorId(Integer operadorId) {
        this.operadorId = operadorId;
    }

    @Override
    public String toString() {
        return "Pago{" +
                "id=" + id +
                ", ticketId=" + ticketId +
                ", montoCobrado=" + montoCobrado +
                ", metodoPago='" + metodoPago + '\'' +
                ", tiempoEstadiaMinutos=" + tiempoEstadiaMinutos +
                ", tarifaAplicadaId=" + tarifaAplicadaId +
                ", fechaHoraPago=" + fechaHoraPago +
                ", operadorId=" + operadorId +
                '}';
    }
}

