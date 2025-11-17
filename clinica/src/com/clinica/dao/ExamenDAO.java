package com.clinica.dao;

import com.clinica.modelos.Examen;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.clinica.conexion.ConexionMySQL;

public class ExamenDAO {

    public void crear(Examen e) throws SQLException {
        String sql = "INSERT INTO examenes (paciente_id, tipo, fecha, estado, precio) VALUES (?, ?, ?, ?, ?)";
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, e.getPacienteId());
            ps.setString(2, e.getTipo());
            ps.setDate(3, e.getFecha());
            ps.setString(4, e.getEstado());
            ps.setDouble(5, e.getPrecio());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) e.setId(rs.getInt(1));
            }
        }
    }

    public List<Examen> buscarPorPaciente(int pacienteId) throws SQLException {
        String sql = "SELECT * FROM examenes WHERE paciente_id = ? ORDER BY fecha DESC";
        List<Examen> lista = new ArrayList<>();
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, pacienteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Examen e = new Examen();
                    e.setId(rs.getInt("id"));
                    e.setPacienteId(rs.getInt("paciente_id"));
                    e.setTipo(rs.getString("tipo"));
                    e.setFecha(rs.getDate("fecha"));
                    e.setEstado(rs.getString("estado"));
                    e.setPrecio(rs.getDouble("precio"));
                    lista.add(e);
                }
            }
        }
        return lista;
    }

    public List<Examen> buscar(String filtro) throws SQLException {
        String sql = "SELECT * FROM examenes WHERE tipo LIKE ? ORDER BY fecha DESC";
        List<Examen> lista = new ArrayList<>();
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, "%" + filtro + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Examen e = new Examen();
                    e.setId(rs.getInt("id"));
                    e.setPacienteId(rs.getInt("paciente_id"));
                    e.setTipo(rs.getString("tipo"));
                    e.setFecha(rs.getDate("fecha"));
                    e.setEstado(rs.getString("estado"));
                    e.setPrecio(rs.getDouble("precio"));
                    lista.add(e);
                }
            }
        }
        return lista;
    }
}
