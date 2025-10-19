package presentacion;

import entidades.Medico;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class MedicoTableModel extends AbstractTableModel{
    private List<Medico> medicos = new ArrayList<>();
    private final String[] columnas = {"ID", "Nombre", "Apellido", "Especialidad", "Costo Consulta"};

    public void setMedicos(List<Medico> medicos) {
        this.medicos = medicos;

        fireTableDataChanged();
    }


    public int getRowCount() {
        return medicos.size();
    }


    public int getColumnCount() {
        return columnas.length;
    }


    public String getColumnName(int columnIndex) {
        return columnas[columnIndex];
    }


    public Object getValueAt(int rowIndex, int columnIndex) {
        Medico medico = medicos.get(rowIndex);
        switch (columnIndex) {
            case 0: return medico.getId();
            case 1: return medico.getNombre();
            case 2: return medico.getApellido();
            case 3: return medico.getEspecialidad();
            case 4: return medico.getCostoConsulta();
            default: return null;
        }
    }
}
