package com.clinica.ui;

import com.clinica.dao.InventarioDAO;
import com.clinica.modelos.Inventario;
import com.clinica.util.BotonModerno;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InventarioFrame extends JFrame {
    private InventarioDAO dao = new InventarioDAO();
    private DefaultTableModel model;

    public InventarioFrame() {
        setTitle("Inventario");
        setSize(800,500);
        setLocationRelativeTo(null);
        init();
    }

    private void init() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        BotonModerno btnListar = new BotonModerno("Listar");
        btnListar.addActionListener(e -> cargar());
        top.add(btnListar);

        model = new DefaultTableModel(new Object[]{"ID","Nombre","Descripción","Cantidad","Stock Mín"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        BotonModerno btnNuevo = new BotonModerno("Nuevo");
        btnNuevo.addActionListener(e -> {
            JDialog dlg = new JDialog(this, "Nuevo item", true);
            dlg.setSize(360,260); dlg.setLocationRelativeTo(this);
            JPanel p = new JPanel(new GridLayout(4,2,6,6));
            JTextField txtNombre = new JTextField(); JTextField txtDesc = new JTextField(); JTextField txtCant = new JTextField(); JTextField txtMin = new JTextField();
            p.add(new JLabel("Nombre:")); p.add(txtNombre);
            p.add(new JLabel("Descripción:")); p.add(txtDesc);
            p.add(new JLabel("Cantidad:")); p.add(txtCant);
            p.add(new JLabel("Stock mínimo:")); p.add(txtMin);
            BotonModerno btnG = new BotonModerno("Guardar");
            btnG.addActionListener(ev -> {
                try {
                    Inventario it = new Inventario();
                    it.setNombre(txtNombre.getText().trim());
                    it.setDescripcion(txtDesc.getText().trim());
                    it.setCantidad(Integer.parseInt(txtCant.getText().trim()));
                    it.setStockMinimo(Integer.parseInt(txtMin.getText().trim()));
                    dao.crear(it);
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

    private void cargar() {
        try {
            List<Inventario> lista = dao.listarTodos();
            model.setRowCount(0);
            for (Inventario it: lista) {
                model.addRow(new Object[]{it.getId(), it.getNombre(), it.getDescripcion(), it.getCantidad(), it.getStockMinimo()});
            }
        } catch(Exception ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }
}
