import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public class ConexionPOS {
    
    // 1. Las credenciales de tu base de datos (¡Lo que se había borrado!)
    private static final String URL = "jdbc:mysql://localhost:3306/osnet_pos";
    private static final String USUARIO = "root"; 
    private static final String PASSWORD = ""; 
    
    // 2. El método que abre la puerta a MySQL
    public static Connection conectar() {
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Error al conectar: " + e.getMessage());
        }
        return conexion;
    }

    // 3. La Prueba de Leyenda
    public static void main(String[] args) {
        if (conectar() != null) {
            System.out.println("¡Éxito total! Conectado a osnet_pos.");
            System.out.println("--- Iniciando Pruebas Pro de Datos ---");
            
            ProductoDAO prodLogica = new ProductoDAO();
            
            // Simulamos que el cajero escanea unas galletas
            String codigoAScanear = "75010111"; 
            System.out.println("\nEscaneando código: " + codigoAScanear);
            Producto p = prodLogica.buscarPorCodigo(codigoAScanear);
            
            if (p != null) {
                System.out.println("¡Producto Encontrado!: " + p.getNombre() + " - Precio: $" + p.getPrecioVenta());
            } else {
                System.out.println("Producto no registrado.");
            }
            
            // Simulamos que el Touch pide la lista de productos
            System.out.println("\n--- Obteniendo Catálogo Completo ---");
            List<Producto> catalogo = prodLogica.listarTodos();
            for (Producto prod : catalogo) {
                System.out.println("-> " + prod.getNombre() + " ($" + prod.getPrecioVenta() + ")");
            }
        }
    }
}