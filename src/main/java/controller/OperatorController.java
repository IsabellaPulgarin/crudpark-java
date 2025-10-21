package controller;
import model.Operador;
import dao.OperadorDao;
import dao.jdbc.JdbcOperadorDao;

public class OperatorController {
    private final OperadorDao operadorDao = new JdbcOperadorDao();

    public Operador findByUsuario(String usuario) {
        try {
            return operadorDao.findByUsuario(usuario);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
