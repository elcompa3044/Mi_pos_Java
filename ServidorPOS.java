import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.List;

public class ServidorPOS {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8085), 0);
        
        server.createContext("/producto", new ProductoHandler());
        server.createContext("/cobrar", new CobroHandler());
        server.createContext("/buscar", new BusquedaHandler()); // Aquí está tu nueva ruta Pro
        server.createContext("/login", new LoginHandler());
        server.setExecutor(null); 
        System.out.println("--- SERVIDOR PRO INICIADO ---");
        server.start();
    }

    // 1. EL QUE BUSCA POR CÓDIGO EXACTO (ESCÁNER)
    static class ProductoHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            String query = exchange.getRequestURI().getQuery();
            String codigo = "0000"; 
            if (query != null && query.contains("codigo=")) {
                codigo = query.split("=")[1];
            }

            ProductoDAO dao = new ProductoDAO();
            Producto p = dao.buscarPorCodigo(codigo);
            
            String respuesta;
            if (p != null) {
                respuesta = "{\"nombre\": \"" + p.getNombre() + "\", \"precio\": " + p.getPrecioVenta() + "}";
            } else {
                respuesta = "{\"error\": \"No existe\"}";
            }

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            byte[] responseBytes = respuesta.getBytes("UTF-8");
            exchange.sendResponseHeaders(200, responseBytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(responseBytes);
            os.close();
        }
    }

    // 2. EL QUE REGISTRA LA VENTA (BOTÓN VERDE)
    static class CobroHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            String query = exchange.getRequestURI().getQuery();
            double total = 0.0;
            if (query != null && query.contains("total=")) {
                total = Double.parseDouble(query.split("=")[1]);
            }

            VentaDAO dao = new VentaDAO();
            int idTicket = dao.registrarVenta(total);

            String respuesta;
            if (idTicket > 0) {
                respuesta = "{\"exito\": true, \"mensaje\": \"¡Venta #" + idTicket + " registrada por $" + total + "!\"}";
            } else {
                respuesta = "{\"exito\": false, \"mensaje\": \"Error al cobrar\"}";
            }

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            byte[] responseBytes = respuesta.getBytes("UTF-8");
            exchange.sendResponseHeaders(200, responseBytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(responseBytes);
            os.close();
        }
    }

    // 3. EL NUEVO: AUTOCOMPLETADO DE NOMBRES
    static class BusquedaHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            
            String query = exchange.getRequestURI().getQuery();
            String texto = "";
            if (query != null && query.contains("q=")) {
                texto = query.split("=")[1];
            }

            ProductoDAO dao = new ProductoDAO();
            List<Producto> lista = dao.buscarSugerencias(texto);

            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < lista.size(); i++) {
                Producto p = lista.get(i);
                json.append("{")
                    .append("\"codigo\": \"").append(p.getCodigoBarras()).append("\",")
                    .append("\"nombre\": \"").append(p.getNombre()).append("\",")
                    .append("\"precio\": ").append(p.getPrecioVenta())
                    .append("}");
                if (i < lista.size() - 1) json.append(",");
            }
            json.append("]");

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            byte[] responseBytes = json.toString().getBytes("UTF-8");
            exchange.sendResponseHeaders(200, responseBytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(responseBytes);
            os.close();
        }
    }
    // 4. HANDLER DE LOGIN DE USUARIOS
    static class LoginHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Permisos CORS (Para que el navegador no bloquee la petición)
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            // Capturar los datos que envía la web (usuario y contraseña)
            String query = exchange.getRequestURI().getQuery();
            String user = "";
            String pass = "";
            
            if (query != null) {
                String[] params = query.split("&");
                for (String param : params) {
                    if (param.startsWith("u=")) user = param.split("=")[1];
                    if (param.startsWith("p=")) pass = param.split("=")[1];
                }
            }

            // Validar en Base de Datos
            UsuarioDAO dao = new UsuarioDAO();
            Usuario u = dao.validarLogin(user, pass);
            
String respuesta;
            if (u != null) {
                respuesta = "{\"exito\": true, \"nombre\": \"" + u.getNombre() + "\", \"rol\": \"" + u.getRol() + "\", " +
                            "\"permisos\": {" +
                            "\"vender\": " + u.isPuedeVender() + ", " +
                            "\"reimprimir\": " + u.isPuedeReimprimir() + ", " +
                            "\"cancelar\": " + u.isPuedeCancelar() + ", " +
                            "\"descuento\": " + u.isPuedeAplicarDescuento() + "}}";
            } else {
                respuesta = "{\"exito\": false, \"mensaje\": \"Credenciales incorrectas\"}";
            }

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            byte[] responseBytes = respuesta.getBytes("UTF-8");
            exchange.sendResponseHeaders(200, responseBytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(responseBytes);
            os.close();
        }
    }
}