package EjBBDD1;



import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibrosDAO {


    // DAO (Data Access Object)
        public void crearTabla() {
            String sql = "CREATE TABLE IF NOT EXISTS Libros (id_libro INTEGER PRIMARY KEY AUTOINCREMENT, titulo TEXT, autor TEXT, id INTEGER)";
            try (Connection conectar = EjBBDD1.ConexionSQLite.connect();
                 Statement stmt = conectar.createStatement()) {
                stmt.execute(sql);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        public void insertar(Libros libros) {
            String sql = "INSERT INTO libros (nombre, edad) VALUES (?, ?)";
            try (Connection conn = Ejemplo1.ConexionSQLite.connect();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, Libros.getNombre());
                pstmt.setInt(2, Libros.getEdad());
                pstmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        public List<Libros> obtenerTodas() {
            List<Libros> personas = new ArrayList<>();
            String sql = "SELECT * FROM Libros ORDER BY id DESC LIMIT 1";
            try (Connection conn = Ejemplo1.ConexionSQLite.connect();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    personas.add(new Libros(rs.getInt("id"), rs.getString("nombre"), rs.getInt("edad")));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return personas;
        }
        public void actualizar(int id, String nombre, int edad) {
            String sql = "UPDATE Libros SET nombre = ?, edad = ? WHERE id = ?";
            try (Connection conn = Ejemplo1.ConexionSQLite.connect();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, nombre);
                pstmt.setInt(2, edad);
                pstmt.setInt(3, id);
                pstmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        public void eliminar(int id) {
            String sql = "DELETE FROM Libros WHERE id = ?";
            try (Connection conn = ConexionSQLite.connect();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

