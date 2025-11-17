package com.clinica.ui;

import com.clinica.dao.ResultadoDAO;
import com.clinica.modelos.Resultado;
import com.clinica.util.BotonModerno;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;

public class ResultadosFrame extends JFrame {
    private ResultadoDAO dao = new ResultadoDAO();
    private DefaultTableModel model;
    private JTable table;

    public ResultadosFrame() {
        setTitle("Resultados");
        setSize(800,500);
        setLocationRelativeTo(null);
        init();
    }

    private void init() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtExamen = new JTextField(8);
        BotonModerno btnListar = new BotonModerno("Listar");
        btnListar.addActionListener(e -> cargar(Integer.parseInt(txtExamen.getText().trim())));
        top.add(new JLabel("ID examen:")); top.add(txtExamen); top.add(btnListar);

        model = new DefaultTableModel(new Object[]{"ID","Descripción","Fecha"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        BotonModerno btnSubir = new BotonModerno("Subir PDF");
        btnSubir.addActionListener(e -> {
            try {
                int examenId = Integer.parseInt(txtExamen.getText().trim());
                JFileChooser fc = new JFileChooser();
                int res = fc.showOpenDialog(this);
                if (res == JFileChooser.APPROVE_OPTION) {
                    File f = fc.getSelectedFile();
                    byte[] data;
                    try (FileInputStream fis = new FileInputStream(f)) {
                        data = fis.readAllBytes();
                    }
                    Resultado r = new Resultado();
                    r.setExamenId(examenId);
                    r.setDescripcion("Archivo subido: " + f.getName());
                    r.setArchivoPdf(data);
                    dao.crear(r);
                    cargar(examenId);
                    JOptionPane.showMessageDialog(this, "Subido");
                }
            } catch(Exception ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });

        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        JPanel south = new JPanel(); south.add(btnSubir);
        add(south, BorderLayout.SOUTH);
    }

    private void cargar(int examenId) {
        try {
            List<com.clinica.modelos.Resultado> lista = dao.listarPorExamen(examenId);
            model.setRowCount(0);
            for (com.clinica.modelos.Resultado r: lista) {
                model.addRow(new Object[]{r.getId(), r.getDescripcion(), r.getFecha()});
            }
        } catch(Exception ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }
}
