package presentacion;

import excepciones.ServiceException;
import entidades.Medico;
import servicios.MedicoServicio;

import javax.swing.*;
import java.awt.*;

public class FormularioMedicoDialog extends JDialog {

    private MedicoServicio medicoService;
    private Medico medicoExistente;


    private JTextField txtNombre = new JTextField(20);
    private JTextField txtApellido = new JTextField(20);
    private JTextField txtEspecialidad = new JTextField(20);
    private JTextField txtCostoConsulta = new JTextField(20);


    public FormularioMedicoDialog(JFrame owner) {
        super(owner, "Nuevo Médico", true);
        this.medicoService = new MedicoServicio();
        this.medicoExistente = null;
        inicializarComponentes();
    }


    public FormularioMedicoDialog(JFrame owner, Medico medico) {
        super(owner, "Modificar Médico", true);
        this.medicoService = new MedicoServicio();
        this.medicoExistente = medico;
        inicializarComponentes();
        cargarDatosMedico();
    }

    private void inicializarComponentes() {

        setLayout(new BorderLayout());

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 10, 10));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelCampos.add(new JLabel("Nombre:"));
        panelCampos.add(txtNombre);
        panelCampos.add(new JLabel("Apellido:"));
        panelCampos.add(txtApellido);
        panelCampos.add(new JLabel("Especialidad:"));
        panelCampos.add(txtEspecialidad);
        panelCampos.add(new JLabel("Costo Consulta:"));
        panelCampos.add(txtCostoConsulta);

        add(panelCampos, BorderLayout.CENTER);


        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        add(panelBotones, BorderLayout.SOUTH);


        btnCancelar.addActionListener(e -> dispose());

        btnGuardar.addActionListener(e -> accionGuardar());

        pack();
        setLocationRelativeTo(getOwner());
    }


    private void cargarDatosMedico() {
        if (this.medicoExistente != null) {
            txtNombre.setText(medicoExistente.getNombre());
            txtApellido.setText(medicoExistente.getApellido());
            txtEspecialidad.setText(medicoExistente.getEspecialidad());
            txtCostoConsulta.setText(String.valueOf(medicoExistente.getCostoConsulta()));
        }
    }


    private void accionGuardar() {


        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String especialidad = txtEspecialidad.getText();
        double costo;

        if (nombre.isEmpty() || apellido.isEmpty() || txtCostoConsulta.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre, Apellido y Costo no pueden estar vacíos.", "Error de Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            costo = Double.parseDouble(txtCostoConsulta.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El costo debe ser un número válido.", "Error de Formato", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            if (medicoExistente == null) {

                Medico nuevoMedico = new Medico(nombre, apellido, especialidad, costo);
                medicoService.crearMedico(nuevoMedico);
            } else {

                medicoExistente.setNombre(nombre);
                medicoExistente.setApellido(apellido);
                medicoExistente.setEspecialidad(especialidad);
                medicoExistente.setCostoConsulta(costo);
                medicoService.actualizarMedico(medicoExistente);
            }


            dispose();

        } catch (ServiceException e) {

            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage(), "Error de Servicio", JOptionPane.ERROR_MESSAGE);
        }
    }
}