public class Usuario {
    private int id;
    private String nombre;
    private String usuario;
    private String rol;
    // --- NUEVAS VARIABLES DE PERMISOS ---
    private boolean puedeVender;
    private boolean puedeReimprimir;
    private boolean puedeCancelar;
    private boolean puedeAplicarDescuento;

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
// Getters y Setters de Permisos
    public boolean isPuedeVender() { return puedeVender; }
    public void setPuedeVender(boolean puedeVender) { this.puedeVender = puedeVender; }

    public boolean isPuedeReimprimir() { return puedeReimprimir; }
    public void setPuedeReimprimir(boolean puedeReimprimir) { this.puedeReimprimir = puedeReimprimir; }

    public boolean isPuedeCancelar() { return puedeCancelar; }
    public void setPuedeCancelar(boolean puedeCancelar) { this.puedeCancelar = puedeCancelar; }

    public boolean isPuedeAplicarDescuento() { return puedeAplicarDescuento; }
    public void setPuedeAplicarDescuento(boolean puedeAplicarDescuento) { this.puedeAplicarDescuento = puedeAplicarDescuento; }
}

