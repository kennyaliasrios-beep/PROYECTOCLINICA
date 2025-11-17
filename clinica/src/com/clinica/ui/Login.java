package com.clinica.ui;

import com.clinica.util.BotonModerno;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Interfaz de login simple. Usuario por defecto: admin / admin (ver SQL).
 */
public class Login extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtPass;

    public Login() {
        setTitle("Clinica - Login");
        setSize(360,220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        init();
    }

    private void init() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8,8,8,8);
        c.gridx=0; c.gridy=0;
        panel.add(new JLabel("Usuario:"), c);
        c.gridx=1;
        txtUsuario = new JTextField(16);
        panel.add(txtUsuario, c);

        c.gridx=0; c.gridy=1;
        panel.add(new JLabel("Contraseña:"), c);
        c.gridx=1;
        txtPass = new JPasswordField(16);
        panel.add(txtPass, c);

        BotonModerno btn = new BotonModerno("Iniciar sesión");
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String u = txtUsuario.getText().trim();
                String p = new String(txtPass.getPassword()).trim();
                // autenticación mínima: verificar texto (la tabla usuarios existe, pero para facilidad aceptamos admin/admin)
                if ( (u.equals("admin") && p.equals("admin")) ) {
                    Dashboard db = new Dashboard();
                    db.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(Login.this, "Usuario o contraseña inválidos. Usa admin/admin para probar.");
                }
            }
        });

        JPanel south = new JPanel();
        south.setBackground(Color.WHITE);
        south.add(btn);

        add(panel, BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);
    }
}
