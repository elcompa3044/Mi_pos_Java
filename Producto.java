public class Producto {
    // Estas son las "propiedades" del objeto, idénticas a las columnas de tu DB
    private int id;
    private String codigoBarras;
    private String nombre;
    private double precioVenta;
    private double stock;
    private String tipoVenta; // 'unidad' o 'granel'
    private String rutaImagen;

    // Constructor vacío (necesario para la IA más adelante)
    public Producto() {}

    // Constructor lleno (para crear productos rápido en código)
    public Producto(int id, String codigoBarras, String nombre, double precioVenta, double stock, String tipoVenta, String rutaImagen) {
        this.id = id;
        this.codigoBarras = codigoBarras;
        this.nombre = nombre;
        this.precioVenta = precioVenta;
        this.stock = stock;
        this.tipoVenta = tipoVenta;
        this.rutaImagen = rutaImagen;
    }

    // --- GETTERS Y SETTERS (Las puertas para leer y escribir los datos) ---
    // (Consejo Pro: En VS Code, escribe 'getter' y el autocompletado te genera todo esto)

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }

    public double getStock() { return stock; }
    public void setStock(double stock) { this.stock = stock; }

    public String getTipoVenta() { return tipoVenta; }
    public void setTipoVenta(String tipoVenta) { this.tipoVenta = tipoVenta; }

    public String getRutaImagen() { return rutaImagen; }
    public void setRutaImagen(String rutaImagen) { this.rutaImagen = rutaImagen; }

    @Override
    public String toString() {
        return this.nombre + " - $" + this.precioVenta;
    }
}