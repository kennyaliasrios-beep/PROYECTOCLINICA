package com.clinica.ui;

import com.clinica.util.BotonModerno;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame {
    public Dashboard() {
        setTitle("Clinica - Dashboard");
        setSize(900,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        init();
    }

    private void init() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.decode("#f5f7fa"));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBackground(Color.decode("#ffffff"));
        top.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        top.add(new JLabel("Clinica - Panel principal"));

        JPanel center = new JPanel();
        center.setBackground(Color.decode("#f5f7fa"));
        center.setLayout(new GridLayout(2,3,12,12));
        center.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        BotonModerno b1 = new BotonModerno("Pacientes");
        b1.addActionListener(e -> new CrudPacientes().setVisible(true));
        BotonModerno b2 = new BotonModerno("Exámenes");
        b2.addActionListener(e -> new CrudExamenes().setVisible(true));
        BotonModerno b3 = new BotonModerno("Resultados");
        b3.addActionListener(e -> new ResultadosFrame().setVisible(true));
        BotonModerno b4 = new BotonModerno("Citas");
        b4.addActionListener(e -> new CitasFrame().setVisible(true));
        BotonModerno b5 = new BotonModerno("Inventario");
        b5.addActionListener(e -> new InventarioFrame().setVisible(true));
        BotonModerno b6 = new BotonModerno("Salir");
        b6.addActionListener(e -> System.exit(0));

        center.add(b1); center.add(b2); center.add(b3);
        center.add(b4); center.add(b5); center.add(b6);

        root.add(top, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);
        add(root);
    }
}
