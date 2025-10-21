package dao;
import model.Operador;
public interface OperadorDao {
    Operador findByUsuario(String usuario) throws Exception;
    Operador findById(int id) throws Exception;
}
