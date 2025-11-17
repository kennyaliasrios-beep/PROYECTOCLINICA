package com.clinica.ui;

import com.clinica.dao.ExamenDAO;
import com.clinica.dao.PacienteDAO;
import com.clinica.modelos.Examen;
import com.clinica.modelos.Paciente;
import com.clinica.util.BotonModerno;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class CrudExamenes extends JFrame {
    private ExamenDAO dao = new ExamenDAO();
    private PacienteDAO pdao = new PacienteDAO();
    private JTable table;
    private DefaultTableModel model;

    public CrudExamenes() {
        setTitle("Exámenes");
        setSize(900,500);
        setLocationRelativeTo(null);
        init();
    }

    private void init() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtFiltro = new JTextField(20);
        BotonModerno btnBuscar = new BotonModerno("Buscar");
        btnBuscar.addActionListener(e -> cargar(txtFiltro.getText().trim()));
        top.add(new JLabel("Filtro tipo:")); top.add(txtFiltro); top.add(btnBuscar);

        model = new DefaultTableModel(new Object[]{"ID","Paciente","Tipo","Fecha","Estado","Precio"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        JPanel acciones = new JPanel();
        BotonModerno btnNuevo = new BotonModerno("Nuevo");
        btnNuevo.addActionListener(e -> mostrarFormulario());
        BotonModerno btnVer = new BotonModerno("Ver por paciente");
        btnVer.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog(this, "ID paciente:");
            try {
                int id = Integer.parseInt(idStr);
                cargarPorPaciente(id);
            } catch(Exception ex){ JOptionPane.showMessageDialog(this, "ID inválido"); }
        });
        acciones.add(btnNuevo); acciones.add(btnVer);

        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(acciones, BorderLayout.SOUTH);
        cargar("");
    }

    private void cargar(String filtro) {
        try {
            List<Examen> lista = dao.buscar(filtro==null?"":filtro);
            model.setRowCount(0);
            for (Examen e: lista) {
                model.addRow(new Object[]{e.getId(), e.getPacienteId(), e.getTipo(), e.getFecha(), e.getEstado(), e.getPrecio()});
            }
        } catch(Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void cargarPorPaciente(int pacienteId) {
        try {
            List<Examen> lista = dao.buscarPorPaciente(pacienteId);
            model.setRowCount(0);
            for (Examen e: lista) {
                model.addRow(new Object[]{e.getId(), e.getPacienteId(), e.getTipo(), e.getFecha(), e.getEstado(), e.getPrecio()});
            }
        } catch(Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void mostrarFormulario() {
        JDialog dlg = new JDialog(this, "Nuevo examen", true);
        dlg.setSize(420,320);
        dlg.setLocationRelativeTo(this);
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets=new Insets(6,6,6,6);
        c.gridx=0;c.gridy=0; p.add(new JLabel("ID paciente:"),c);
        c.gridx=1; JTextField txtPid = new JTextField(12); p.add(txtPid,c);
        c.gridx=0;c.gridy=1; p.add(new JLabel("Tipo:"),c);
        c.gridx=1; JTextField txtTipo = new JTextField(12); p.add(txtTipo,c);
        c.gridx=0;c.gridy=2; p.add(new JLabel("Fecha (yyyy-mm-dd):"),c);
        c.gridx=1; JTextField txtFecha = new JTextField(12); p.add(txtFecha,c);
        c.gridx=0;c.gridy=3; p.add(new JLabel("Precio:"),c);
        c.gridx=1; JTextField txtPrecio = new JTextField(12); p.add(txtPrecio,c);

        BotonModerno btnGuardar = new BotonModerno("Guardar");
        btnGuardar.addActionListener(e -> {
            try {
                Examen ex = new Examen();
                ex.setPacienteId(Integer.parseInt(txtPid.getText().trim()));
                ex.setTipo(txtTipo.getText().trim());
                ex.setFecha(Date.valueOf(txtFecha.getText().trim()));
                ex.setEstado("PENDIENTE");
                ex.setPrecio(Double.parseDouble(txtPrecio.getText().trim()));
                dao.crear(ex);
                cargar("");
                dlg.dispose();
            } catch(Exception ex){ JOptionPane.showMessageDialog(dlg, ex.getMessage()); }
        });

        JPanel south = new JPanel(); south.add(btnGuardar);
        dlg.add(p, BorderLayout.CENTER); dlg.add(south, BorderLayout.SOUTH);
        dlg.setVisible(true);
    }
}
