package com.clinica.ui;

import com.clinica.dao.PacienteDAO;
import com.clinica.modelos.Paciente;
import com.clinica.util.BotonModerno;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class CrudPacientes extends JFrame {
    private PacienteDAO dao = new PacienteDAO();
    private JTable table;
    private DefaultTableModel model;

    public CrudPacientes() {
        setTitle("Pacientes");
        setSize(800,500);
        setLocationRelativeTo(null);
        init();
    }

    private void init() {
        JPanel root = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtBuscar = new JTextField(20);
        BotonModerno btnBuscar = new BotonModerno("Buscar");
        btnBuscar.addActionListener(e -> cargar(txtBuscar.getText().trim()));
        top.add(new JLabel("Búsqueda:")); top.add(txtBuscar); top.add(btnBuscar);

        model = new DefaultTableModel(new Object[]{"ID","CI","Nombre","Nacimiento","Sexo","Tel","Email","Dirección"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        JPanel acciones = new JPanel();
        BotonModerno btnNuevo = new BotonModerno("Nuevo");
        btnNuevo.addActionListener(e -> mostrarFormulario(null));
        BotonModerno btnEditar = new BotonModerno("Editar");
        btnEditar.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row==-1) { JOptionPane.showMessageDialog(this,"Seleccione un paciente"); return; }
            int id = (int) model.getValueAt(row,0);
            try { Paciente p = dao.obtenerPorId(id); mostrarFormulario(p); } catch(Exception ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });
        BotonModerno btnEliminar = new BotonModerno("Eliminar");
        btnEliminar.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row==-1) { JOptionPane.showMessageDialog(this,"Seleccione un paciente"); return; }
            int id = (int) model.getValueAt(row,0);
            try { dao.eliminar(id); cargar(""); JOptionPane.showMessageDialog(this,"Eliminado"); } catch(Exception ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });
        acciones.add(btnNuevo); acciones.add(btnEditar); acciones.add(btnEliminar);

        root.add(top, BorderLayout.NORTH);
        root.add(scroll, BorderLayout.CENTER);
        root.add(acciones, BorderLayout.SOUTH);
        add(root);
        cargar("");
    }

    private void cargar(String filtro) {
        try {
            List<Paciente> lista = dao.buscar(filtro==null?"":filtro);
            model.setRowCount(0);
            for (Paciente p: lista) {
                model.addRow(new Object[]{p.getId(), p.getCi(), p.getNombre(), p.getFechaNacimiento(), p.getSexo(), p.getTelefono(), p.getEmail(), p.getDireccion()});
            }
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void mostrarFormulario(Paciente p) {
        JDialog dlg = new JDialog(this, "Paciente", true);
        dlg.setSize(420,380);
        dlg.setLocationRelativeTo(this);
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets=new Insets(6,6,6,6);
        c.gridx=0;c.gridy=0; panel.add(new JLabel("CI:"),c);
        c.gridx=1; JTextField txtCi = new JTextField(18); panel.add(txtCi,c);
        c.gridx=0;c.gridy=1; panel.add(new JLabel("Nombre:"),c);
        c.gridx=1; JTextField txtNombre = new JTextField(18); panel.add(txtNombre,c);
        c.gridx=0;c.gridy=2; panel.add(new JLabel("Fecha Nac (yyyy-mm-dd):"),c);
        c.gridx=1; JTextField txtFecha = new JTextField(18); panel.add(txtFecha,c);
        c.gridx=0;c.gridy=3; panel.add(new JLabel("Sexo:"),c);
        c.gridx=1; JTextField txtSexo = new JTextField(18); panel.add(txtSexo,c);
        c.gridx=0;c.gridy=4; panel.add(new JLabel("Teléfono:"),c);
        c.gridx=1; JTextField txtTel = new JTextField(18); panel.add(txtTel,c);
        c.gridx=0;c.gridy=5; panel.add(new JLabel("Email:"),c);
        c.gridx=1; JTextField txtEmail = new JTextField(18); panel.add(txtEmail,c);
        c.gridx=0;c.gridy=6; panel.add(new JLabel("Dirección:"),c);
        c.gridx=1; JTextField txtDir = new JTextField(18); panel.add(txtDir,c);

        if (p!=null) {
            txtCi.setText(p.getCi());
            txtNombre.setText(p.getNombre());
            if (p.getFechaNacimiento()!=null) txtFecha.setText(p.getFechaNacimiento().toString());
            txtSexo.setText(p.getSexo());
            txtTel.setText(p.getTelefono());
            txtEmail.setText(p.getEmail());
            txtDir.setText(p.getDireccion());
        }

        BotonModerno btnGuardar = new BotonModerno("Guardar");
        btnGuardar.addActionListener(e -> {
            try {
                Paciente pac = p==null? new Paciente(): p;
                pac.setCi(txtCi.getText().trim());
                pac.setNombre(txtNombre.getText().trim());
                if (!txtFecha.getText().trim().isEmpty()) pac.setFechaNacimiento(Date.valueOf(txtFecha.getText().trim()));
                pac.setSexo(txtSexo.getText().trim());
                pac.setTelefono(txtTel.getText().trim());
                pac.setEmail(txtEmail.getText().trim());
                pac.setDireccion(txtDir.getText().trim());
                if (p==null) dao.crear(pac); else dao.actualizar(pac);
                cargar("");
                dlg.dispose();
            } catch(Exception ex) { JOptionPane.showMessageDialog(dlg, ex.getMessage()); }
        });

        JPanel south = new JPanel(); south.add(btnGuardar);
        dlg.add(panel, BorderLayout.CENTER);
        dlg.add(south, BorderLayout.SOUTH);
        dlg.setVisible(true);
    }
}
