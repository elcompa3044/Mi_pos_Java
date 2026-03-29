import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {
    
    // Instancia de nuestra conexión existente (asegúrate de que COL/ConexionPOS.java esté bien)
    

    /**
     * Consulta 1: Buscar un producto por su código de barras (Para el Escáner)
     */
    public Producto buscarPorCodigo(String codigo) {
        String sql = "SELECT * FROM productos WHERE codigo_barras = ?";
        Producto productoFound = null;

        try (Connection con = ConexionPOS.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, codigo); // Inyectamos el código de forma segura
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Creamos el objeto Producto con los datos de la DB
                productoFound = new Producto(
                    rs.getInt("id"),
                    rs.getString("codigo_barras"),
                    rs.getString("nombre"),
                    rs.getDouble("precio_venta"),
                    rs.getDouble("stock"),
                    rs.getString("tipo_venta"),
                    rs.getString("ruta_imagen")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error Pro al buscar producto: " + e.getMessage());
        }
        return productoFound;
    }

    /**
     * Consulta 2: Listar todos los productos (Para poblar tu interfaz touch)
     */
    public List<Producto> listarTodos() {
        String sql = "SELECT * FROM productos";
        List<Producto> lista = new ArrayList<>();

        try (Connection con = ConexionPOS.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto(
                    rs.getInt("id"),
                    rs.getString("codigo_barras"),
                    rs.getString("nombre"),
                    rs.getDouble("precio_venta"),
                    rs.getDouble("stock"),
                    rs.getString("tipo_venta"),
                    rs.getString("ruta_imagen")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error Pro al listar productos: " + e.getMessage());
        }
        return lista;
    }
    // Nuevo método Pro: Buscar lista de sugerencias por texto
    public java.util.List<Producto> buscarSugerencias(String texto) {
        // El LIMIT 10 es para no saturar la pantalla si hay 1000 productos iguales
        String sql = "SELECT * FROM productos WHERE nombre LIKE ? OR codigo_barras LIKE ? LIMIT 10";
        java.util.List<Producto> lista = new java.util.ArrayList<>();

        try (Connection con = ConexionPOS.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            // Los signos de porcentaje % significan "cualquier texto antes o después"
            String busqueda = "%" + texto + "%"; 
            ps.setString(1, busqueda);
            ps.setString(2, busqueda);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Producto(
                    rs.getInt("id"), rs.getString("codigo_barras"),
                    rs.getString("nombre"), rs.getDouble("precio_venta"),
                    rs.getDouble("stock"), rs.getString("tipo_venta"), rs.getString("ruta_imagen")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error Pro al buscar sugerencias: " + e.getMessage());
        }
        return lista;
    }
}
