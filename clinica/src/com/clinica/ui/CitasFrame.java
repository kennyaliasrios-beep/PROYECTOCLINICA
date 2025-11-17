package com.clinica.ui;

import com.clinica.dao.CitaDAO;
import com.clinica.modelos.Cita;
import com.clinica.util.BotonModerno;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

public class CitasFrame extends JFrame {
    private CitaDAO dao = new CitaDAO();
    private DefaultTableModel model;

    public CitasFrame() {
        setTitle("Citas");
        setSize(800,500);
        setLocationRelativeTo(null);
        init();
    }

    private void init() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtFecha = new JTextField(10);
        BotonModerno btnListar = new BotonModerno("Listar por fecha");
        btnListar.addActionListener(e -> cargar(Date.valueOf(txtFecha.getText().trim())));
        top.add(new JLabel("Fecha (yyyy-mm-dd):")); top.add(txtFecha); top.add(btnListar);

        model = new DefaultTableModel(new Object[]{"ID","Paciente ID","Fecha","Hora","Estado"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        BotonModerno btnNuevo = new BotonModerno("Nuevo");
        btnNuevo.addActionListener(e -> {
            JDialog dlg = new JDialog(this, "Nueva cita", true);
            dlg.setSize(360,240); dlg.setLocationRelativeTo(this);
            JPanel p = new JPanel(new GridLayout(4,2,6,6));
            JTextField txtPid = new JTextField(); JTextField txtF = new JTextField(); JTextField txtH = new JTextField();
            JComboBox<String> cbEstado = new JComboBox<>(new String[]{"PENDIENTE","ATENDIDO","CANCELADO"});
            p.add(new JLabel("Paciente ID:")); p.add(txtPid);
            p.add(new JLabel("Fecha (yyyy-mm-dd):")); p.add(txtF);
            p.add(new JLabel("Hora (HH:MM:SS):")); p.add(txtH);
            p.add(new JLabel("Estado:")); p.add(cbEstado);
            BotonModerno btnG = new BotonModerno("Guardar");
            btnG.addActionListener(ev -> {
                try {
                    Cita c = new Cita();
                    c.setPacienteId(Integer.parseInt(txtPid.getText().trim()));
                    c.setFecha(Date.valueOf(txtF.getText().trim()));
                    c.setHora(Time.valueOf(txtH.getText().trim()));
                    c.setEstado(cbEstado.getSelectedItem().toString());
                    dao.crear(c);
                    dlg.dispose();
                } catch(Exception ex){ JOptionPane.showMessageDialog(dlg, ex.getMessage()); }
            });
            dlg.add(p, BorderLayout.CENTER);
            JPanel s = new JPanel(); s.add(btnG); dlg.add(s, BorderLayout.SOUTH);
            dlg.setVisible(true);
        });

        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(btnNuevo, BorderLayout.SOUTH);
    }

    private void cargar(Date fecha) {
        try {
            List<Cita> lista = dao.listarPorFecha(fecha);
            model.setRowCount(0);
            for (Cita c: lista) {
                model.addRow(new Object[]{c.getId(), c.getPacienteId(), c.getFecha(), c.getHora(), c.getEstado()});
            }
        } catch(Exception ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }
}
