package com.clinica.dao;

import com.clinica.modelos.Cita;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.clinica.conexion.ConexionMySQL;

public class CitaDAO {

    public void crear(Cita c) throws SQLException {
        String sql = "INSERT INTO citas (paciente_id, fecha, hora, estado) VALUES (?, ?, ?, ?)";
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, c.getPacienteId());
            ps.setDate(2, c.getFecha());
            ps.setTime(3, c.getHora());
            ps.setString(4, c.getEstado());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) c.setId(rs.getInt(1));
            }
        }
    }

    public List<Cita> listarPorFecha(Date fecha) throws SQLException {
        String sql = "SELECT * FROM citas WHERE fecha = ? ORDER BY hora";
        List<Cita> lista = new ArrayList<>();
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setDate(1, fecha);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cita c = new Cita();
                    c.setId(rs.getInt("id"));
                    c.setPacienteId(rs.getInt("paciente_id"));
                    c.setFecha(rs.getDate("fecha"));
                    c.setHora(rs.getTime("hora"));
                    c.setEstado(rs.getString("estado"));
                    lista.add(c);
                }
            }
        }
        return lista;
    }
}
