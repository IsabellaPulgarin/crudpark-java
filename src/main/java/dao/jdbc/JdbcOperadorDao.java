package dao.jdbc;
import dao.OperadorDao;
import model.Operador;
import config.DB;
import java.sql.*;

public class JdbcOperadorDao implements OperadorDao {

    @Override
    public Operador findByUsuario(String usuario) throws Exception {
        String sql = "SELECT id, nombre, usuario, password_hash, email, activo FROM operadores WHERE usuario = ?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Operador op = new Operador();
                    op.setId(rs.getInt("id"));
                    op.setNombre(rs.getString("nombre"));
                    op.setUsuario(rs.getString("usuario"));
                    op.setPasswordHash(rs.getString("password_hash"));
                    op.setEmail(rs.getString("email"));
                    op.setActivo(rs.getBoolean("activo"));
                    return op;
                }
                return null;
            }
        }
    }

    @Override
    public Operador findById(int id) throws Exception {
        String sql = "SELECT id, nombre, usuario, password_hash, email, activo FROM operadores WHERE id = ?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Operador op = new Operador();
                    op.setId(rs.getInt("id"));
                    op.setNombre(rs.getString("nombre"));
                    op.setUsuario(rs.getString("usuario"));
                    op.setPasswordHash(rs.getString("password_hash"));
                    op.setEmail(rs.getString("email"));
                    op.setActivo(rs.getBoolean("activo"));
                    return op;
                }
                return null;
            }
        }
    }
}
