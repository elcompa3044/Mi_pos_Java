import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class VentaDAO {
    
    // Método que registra la venta y nos devuelve el número de ticket generado
    public int registrarVenta(double total) {
        // La instrucción SQL para guardar en tu tabla ventas
        String sql = "INSERT INTO ventas (usuario_id, total, metodo_pago, pago_con, cambio) VALUES (1, ?, 'efectivo', ?, 0.0)";
        int idTicket = -1;

        // Abrimos la conexión
        try (Connection con = ConexionPOS.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setDouble(1, total); // Metemos el total a cobrar
            ps.setDouble(2, total); // Simulamos que pagó exacto
            
            ps.executeUpdate(); // Ejecutamos el guardado
            
            // Preguntamos qué número de ticket le asignó MySQL
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                idTicket = rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error Pro al guardar venta: " + e.getMessage());
        }
        return idTicket; // Devolvemos el número de ticket
    }
}