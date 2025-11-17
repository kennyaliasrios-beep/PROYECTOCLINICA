package com.clinica.util;

import javax.swing.*;
import java.awt.*;

public class BotonModerno extends JButton {
    public BotonModerno(String texto) {
        super(texto);
        setForeground(Color.WHITE);
        setBackground(new Color(52,152,219));
        setFocusPainted(false);
        setBorder(BorderFactory.createEmptyBorder(8,16,8,16));
        setFont(new Font("Segoe UI", Font.BOLD, 14));
    }
}
