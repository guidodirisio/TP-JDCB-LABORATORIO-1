package servicios;

import datos.MedicoDAO;
import datos.MedicoDAOH2Impl;
import excepciones.DAOException;
import excepciones.ObjetoDuplicadoException;
import excepciones.ServiceException;
import entidades.Medico;

import java.util.List;

public class MedicoServicio {
    private MedicoDAO medicoDAO;
    public MedicoServicio(){
        this.medicoDAO = new MedicoDAOH2Impl();
    }

    public MedicoServicio(MedicoDAO medicoDAO) {
        this.medicoDAO = medicoDAO;
    }

    public void crearMedico(Medico medico) throws ServiceException {
        try {
            this.medicoDAO.crearMedico(medico);
        } catch (ObjetoDuplicadoException e) {
            throw new ServiceException("El médico que intenta crear ya existe.", e);
        } catch (DAOException e) {
            throw new ServiceException("Error al crear el médico.", e);
        }
    }
    public void actualizarMedico(Medico medico) throws ServiceException {
        try {
            this.medicoDAO.actualizarMedico(medico);
        } catch (DAOException e) {
            throw new ServiceException("Error al actualizar el médico.", e);
        }
    }

    public void eliminarMedico(int id) throws ServiceException {
        try {
            this.medicoDAO.eliminarMedico(id);
        } catch (DAOException e) {
            throw new ServiceException("Error al eliminar el médico.", e);
        }
    }

    public Medico obtenerPorId(int id) throws ServiceException {
        try {
            return this.medicoDAO.obtenerPorId(id);
        } catch (DAOException e) {
            throw new ServiceException("Error al obtener el médico.", e);
        }
    }

    public List<Medico> obtenerTodos() throws ServiceException {
        try {
            return this.medicoDAO.obtenerTodos();
        } catch (DAOException e) {
            throw new ServiceException("Error al listar los médicos.", e);
        }
    }
}
