package avengers;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.Collection;

public class Ventana {

    private JPanel panelPrincipal;
    private JTextField txtId;
    private JTextField txtMision;
    private JTextField txtNombre;
    private JSpinner spnPeligrosidad;
    private JTextField txtPagoMensual;
    private JButton btnRegistrar;
    private JButton btnModificar;
    private JButton btnCargarPorId;
    private JButton btnLimpiar;
    private JTable tblAvengers;

    private DefaultTableModel modeloTabla;

    private final Servicio service;

    public Ventana(Servicio service) {
        this.service = service;

        spnPeligrosidad.setModel(new SpinnerNumberModel(1, 1, 5, 1));

        modeloTabla = new DefaultTableModel(
                new Object[]{
                        "ID", "Nombre", "Misión", "Peligrosidad",
                        "Pago mensual", "Aporte Fondo", "Impuesto anual", "Pago neto mensual"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tabla solo lectura
            }
        };
        tblAvengers.setModel(modeloTabla);

        btnRegistrar.addActionListener(e -> {
            registrarAvenger();
            actualizarTabla();
        });

        btnModificar.addActionListener(e -> {
            modificarAvenger();
            actualizarTabla();
        });

        btnCargarPorId.addActionListener(e -> cargarAvengerPorId());

        btnLimpiar.addActionListener(e -> limpiarFormulario());

        actualizarTabla();
    }

    public JPanel getPanelPrincipal() {
        return panelPrincipal;
    }


    private void registrarAvenger() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String nombre = txtNombre.getText().trim();
            String mision = txtMision.getText().trim();
            int nivel = (Integer) spnPeligrosidad.getValue();
            double pagoMensual = Double.parseDouble(txtPagoMensual.getText().trim());

            if (nombre.isEmpty() || mision.isEmpty()) {
                JOptionPane.showMessageDialog(panelPrincipal,
                        "Nombre y misión no pueden estar vacíos.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Avenger a = new Avenger(id, nombre, mision, nivel, pagoMensual);
            service.registrarAvenger(a);

            JOptionPane.showMessageDialog(panelPrincipal,
                    "Avenger registrado correctamente.");

            limpiarFormulario();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(panelPrincipal,
                    "ID y Pago mensual deben ser numéricos.",
                    "Error de formato",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificarAvenger() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            Avenger existente = service.obtenerPorId(id);

            if (existente == null) {
                JOptionPane.showMessageDialog(panelPrincipal,
                        "No existe un Avenger con ese ID.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String nombre = txtNombre.getText().trim();
            String mision = txtMision.getText().trim();
            int nivel = (Integer) spnPeligrosidad.getValue();
            double pagoMensual = Double.parseDouble(txtPagoMensual.getText().trim());

            existente.setNombre(nombre);
            existente.setMision(mision);
            existente.setNivelPeligrosidad(nivel);
            existente.setPagoMensual(pagoMensual);

            service.registrarAvenger(existente); // reutilizamos guardar

            JOptionPane.showMessageDialog(panelPrincipal,
                    "Avenger modificado correctamente.");

            limpiarFormulario();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(panelPrincipal,
                    "ID y Pago mensual deben ser numéricos.",
                    "Error de formato",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarAvengerPorId() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            Avenger a = service.obtenerPorId(id);

            if (a == null) {
                JOptionPane.showMessageDialog(panelPrincipal,
                        "No existe un Avenger con ese ID.",
                        "Información",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            txtNombre.setText(a.getNombre());
            txtMision.setText(a.getMision());
            spnPeligrosidad.setValue(a.getNivelPeligrosidad());
            txtPagoMensual.setText(String.valueOf(a.getPagoMensual()));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(panelPrincipal,
                    "El ID debe ser numérico.",
                    "Error de formato",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtNombre.setText("");
        txtMision.setText("");
        spnPeligrosidad.setValue(1);
        txtPagoMensual.setText("");
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);

        Collection<Avenger> avengers = service.obtenerTodos();

        for (Avenger a : avengers) {
            double aporte = service.calcularAporteFondo(a);
            double impuestoAnual = service.calcularImpuestoAnual(a);
            double pagoNetoMensual = service.calcularPagoNetoMensual(a);

            modeloTabla.addRow(new Object[]{
                    a.getId(),
                    a.getNombre(),
                    a.getMision(),
                    a.getNivelPeligrosidad(),
                    String.format("%.2f", a.getPagoMensual()),
                    String.format("%.2f", aporte),
                    String.format("%.2f", impuestoAnual),
                    String.format("%.2f", pagoNetoMensual)
            });
        }
    }
}
