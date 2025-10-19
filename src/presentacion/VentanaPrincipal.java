package presentacion;

import excepciones.ServiceException;
import entidades.Medico;
import servicios.MedicoServicio;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private MedicoServicio medicoService;
    private MedicoTableModel medicoTableModel;
    private JTable tablaMedicos;

    public VentanaPrincipal() {
        this.medicoService = new MedicoServicio();
        this.medicoTableModel = new MedicoTableModel();

        // Configuración básica del JFrame
        setTitle("Gestión de Médicos - Turnera Médica (TP)");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- Layout y Componentes ---
        setLayout(new BorderLayout());

        // 1. Tabla (Centro)
        tablaMedicos = new JTable(medicoTableModel);
        JScrollPane scrollPane = new JScrollPane(tablaMedicos);
        add(scrollPane, BorderLayout.CENTER);

        // 2. Botones (Sur)
        JPanel panelBotones = new JPanel(new FlowLayout());
        JButton btnAgregar = new JButton("Agregar");
        JButton btnModificar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.SOUTH);

        // --- Acciones (Listeners) ---
        btnAgregar.addActionListener(e -> accionAgregar());
        btnModificar.addActionListener(e -> accionModificar());
        btnEliminar.addActionListener(e -> accionEliminar());

        // Cargar los datos iniciales al abrir la ventana
        cargarMedicos();
    }

    /**
     * (R)EAD - Recarga la tabla con datos de la BD.
     */
    private void cargarMedicos() {
        try {
            medicoTableModel.setMedicos(medicoService.obtenerTodos());
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar médicos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * (C)REATE - Abre el diálogo de creación.
     */
    private void accionAgregar() {
        FormularioMedicoDialog dialog = new FormularioMedicoDialog(this);
        dialog.setVisible(true);

        // Al cerrarse el diálogo, refrescamos la tabla
        cargarMedicos();
    }

    /**
     * (U)PDATE - Abre el diálogo de modificación.
     */
    private void accionModificar() {
        int filaSeleccionada = tablaMedicos.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un médico para modificar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Obtenemos el ID de la tabla (Columna 0)
        int idMedico = (int) medicoTableModel.getValueAt(filaSeleccionada, 0);

        try {
            // Buscamos el objeto Medico completo
            Medico medicoAModificar = medicoService.obtenerPorId(idMedico);
            if (medicoAModificar == null) {
                JOptionPane.showMessageDialog(this, "No se encontró el médico seleccionado.", "Error", JOptionPane.ERROR_MESSAGE);
                cargarMedicos(); // Refrescar por si fue borrado
                return;
            }

            // Abrimos el diálogo, pero esta vez pasándole el médico
            FormularioMedicoDialog dialog = new FormularioMedicoDialog(this, medicoAModificar);
            dialog.setVisible(true);

            // Al cerrarse, refrescamos la tabla
            cargarMedicos();

        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(this, "Error al obtener datos del médico: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * (D)ELETE - Elimina el registro seleccionado.
     */
    private void accionEliminar() {
        int filaSeleccionada = tablaMedicos.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un médico para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Pedimos confirmación
        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de que desea eliminar a este médico?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int idMedico = (int) medicoTableModel.getValueAt(filaSeleccionada, 0);
            try {
                medicoService.eliminarMedico(idMedico);
                // Refrescamos la tabla para que se vea el cambio
                cargarMedicos();
            } catch (ServiceException e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar el médico: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
