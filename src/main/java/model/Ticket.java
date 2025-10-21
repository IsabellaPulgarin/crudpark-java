package model;
import java.time.LocalDateTime;
public class Ticket {
    private int id;
    private String placa;
    private String tipoVehiculo;
    private LocalDateTime fechaHoraIngreso;
    private LocalDateTime fechaHoraSalida;
    private Integer operadorIngresoId;
    private Integer operadorSalidaId;
    private String codigoQr;
    private String estado;
    private String nameOperadorIngreso;
    private Float total;

    public Ticket() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getTipoVehiculo() { return tipoVehiculo; }
    public void setTipoVehiculo(String tipoVehiculo) { this.tipoVehiculo = tipoVehiculo; }
    public java.time.LocalDateTime getFechaHoraIngreso() { return fechaHoraIngreso; }
    public void setFechaHoraIngreso(java.time.LocalDateTime fechaHoraIngreso) { this.fechaHoraIngreso = fechaHoraIngreso; }
    public java.time.LocalDateTime getFechaHoraSalida() { return fechaHoraSalida; }
    public void setFechaHoraSalida(java.time.LocalDateTime fechaHoraSalida) { this.fechaHoraSalida = fechaHoraSalida; }
    public Integer getOperadorIngresoId() { return operadorIngresoId; }
    public void setOperadorIngresoId(Integer operadorIngresoId) { this.operadorIngresoId = operadorIngresoId; }
    public Integer getOperadorSalidaId() { return operadorSalidaId; }
    public void setOperadorSalidaId(Integer operadorSalidaId) { this.operadorSalidaId = operadorSalidaId; }
    public String getCodigoQr() { return codigoQr; }
    public void setCodigoQr(String codigoQr) { this.codigoQr = codigoQr; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getNameOperadorIngreso() {return nameOperadorIngreso;}
    public void setNameOperadorIngreso(String nameOperadorIngreso) {this.nameOperadorIngreso = nameOperadorIngreso;}
    public Float getTotal() {return total;}
    public void setTotal(Float total) {this.total = total;}
}
