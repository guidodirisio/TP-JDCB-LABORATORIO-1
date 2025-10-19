package datos;

import entidades.Medico;
import excepciones.DAOException;
import java.util.List;



public interface MedicoDAO {
    void crearMedico(Medico medico) throws DAOException;

    Medico obtenerPorId(int id) throws DAOException;
    List<Medico> obtenerTodos() throws DAOException;

    void actualizarMedico (Medico medico) throws DAOException;

    void eliminarMedico(int id) throws DAOException;

}
