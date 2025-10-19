package datos;

import datos.MedicoDAO;
import excepciones.DAOException;
import excepciones.ObjetoDuplicadoException;
import entidades.Medico;
import datos.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAOH2Impl implements MedicoDAO {

    public void crearMedico(Medico medico) throws DAOException {
        String nombre = medico.getNombre();
        String apellido = medico.getApellido();
        String especialidad = medico.getEspecialidad();
        double costoConsulta = medico.getCostoConsulta();

        String sql = "INSERT INTO MEDICOS (nombre, apellido, especialidad, costo_consulta) VALUES ('" +
                nombre + "', '" + apellido + "', '" + especialidad + "', " + costoConsulta + ")";

        Connection conn = ConexionDB.connect();
        try {
            Statement s = conn.createStatement();
            s.executeUpdate(sql);
            conn.commit();
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException e1) {
                throw new DAOException("Error al hacer rollback", e1);
            }

            if (e.getErrorCode() == 27001) {
                throw new ObjetoDuplicadoException("Error al crear el médico", e);
            }
            if (e.getErrorCode() == 23505) {
                throw new ObjetoDuplicadoException("El nombre ya esta en uso", e);
            }

            throw new DAOException("Error al crear el médico en la base de datos", e);

        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public Medico obtenerPorId(int id) throws DAOException {
        String sql = "SELECT * FROM MEDICOS WHERE id = " + id;
        Connection conn = ConexionDB.connect();
        Medico medico = null;

        try {
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery(sql);

            if (rs.next()) {
                medico = new Medico(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("especialidad"),
                        rs.getDouble("costo_consulta")
                );
            }

        } catch (SQLException e) {

            throw new DAOException("Error al obtener el médico por ID", e);
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return medico;
    }

    @Override
    public List<Medico> obtenerTodos() throws DAOException {
        List<Medico> medicos = new ArrayList<>();
        String sql = "SELECT * FROM MEDICOS ORDER BY apellido, nombre";
        Connection conn = ConexionDB.connect();

        try {
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery(sql);

            while (rs.next()) {
                Medico medico = new Medico(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("especialidad"),
                        rs.getDouble("costo_consulta")
                );
                medicos.add(medico);
            }
        } catch (SQLException e) {

            try {
                conn.rollback();
            } catch (SQLException e1) {
                throw new DAOException("Error al hacer rollback en listarTodos", e1);
            }
            throw new DAOException("Error al obtener la lista de médicos", e);
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return medicos;
    }

    public void actualizarMedico(Medico medico) throws DAOException {
        String sql = "UPDATE MEDICOS SET " +
                "nombre = '" + medico.getNombre() + "', " +
                "apellido = '" + medico.getApellido() + "', " +
                "especialidad = '" + medico.getEspecialidad() + "', " +
                "costo_consulta = " + medico.getCostoConsulta() + " " +
                "WHERE id = " + medico.getId();

        Connection conn = ConexionDB.connect();
        try {
            Statement s = conn.createStatement();
            s.executeUpdate(sql);
            conn.commit();
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException e1) {
                throw new DAOException("Error al hacer rollback en actualizar", e1);
            }
            throw new DAOException("Error al actualizar el médico", e);
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void eliminarMedico(int id) throws DAOException {
        String sql = "DELETE FROM MEDICOS WHERE id = " + id;
        Connection conn = ConexionDB.connect();

        try {
            Statement s = conn.createStatement();
            s.executeUpdate(sql);
            conn.commit();
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException e1) {
                throw new DAOException("Error al hacer rollback en eliminar", e1);
            }
            throw new DAOException("Error al eliminar el médico", e);
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }
}
