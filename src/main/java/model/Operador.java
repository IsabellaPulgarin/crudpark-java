package model;
public class Operador {
    private int id;
    private String nombre;
    private String usuario;
    private String passwordHash;
    private String email;
    private boolean activo;

    public Operador() {}

    public Operador(int id, String nombre, String usuario, String passwordHash, String email, boolean activo) {
        this.id = id; this.nombre = nombre; this.usuario = usuario; this.passwordHash = passwordHash; this.email = email; this.activo = activo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
