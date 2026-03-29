import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {
    
    public Usuario validarLogin(String user, String pass) {
        Usuario u = null;
        
        // El JOIN une la tabla de usuarios con la de permisos usando el ID
        String sql = "SELECT u.id, u.nombre, u.usuario, u.rol, " +
                     "p.puede_vender, p.puede_reimprimir, p.puede_cancelar, p.puede_aplicar_descuento " +
                     "FROM usuarios u " +
                     "LEFT JOIN permisos p ON u.id = p.usuario_id " +
                     "WHERE u.usuario = ? AND u.password = ? AND u.estado = true";
        
        try (Connection conn = ConexionPOS.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setString(1, user);
            pstmt.setString(2, pass);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                u = new Usuario();
                // Datos básicos
                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setUsuario(rs.getString("usuario"));
                u.setRol(rs.getString("rol"));
                
                // Nuevos Permisos (Booleanos)
                u.setPuedeVender(rs.getBoolean("puede_vender"));
                u.setPuedeReimprimir(rs.getBoolean("puede_reimprimir"));
                u.setPuedeCancelar(rs.getBoolean("puede_cancelar"));
                u.setPuedeAplicarDescuento(rs.getBoolean("puede_aplicar_descuento"));
            }
        } catch (Exception e) {
            System.out.println("Error al validar usuario con permisos: " + e.getMessage());
        }
        return u; 
    }
}