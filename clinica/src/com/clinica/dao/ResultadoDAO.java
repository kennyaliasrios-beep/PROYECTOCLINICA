package com.clinica.dao;

import com.clinica.modelos.Resultado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.clinica.conexion.ConexionMySQL;

public class ResultadoDAO {

    public void crear(Resultado r) throws SQLException {
        String sql = "INSERT INTO resultados (examen_id, descripcion, archivo_pdf) VALUES (?, ?, ?)";
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getExamenId());
            ps.setString(2, r.getDescripcion());
            ps.setBytes(3, r.getArchivoPdf());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) r.setId(rs.getInt(1));
            }
        }
    }

    public List<Resultado> listarPorExamen(int examenId) throws SQLException {
        String sql = "SELECT * FROM resultados WHERE examen_id = ? ORDER BY fecha DESC";
        List<Resultado> lista = new ArrayList<>();
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, examenId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Resultado r = new Resultado();
                    r.setId(rs.getInt("id"));
                    r.setExamenId(rs.getInt("examen_id"));
                    r.setDescripcion(rs.getString("descripcion"));
                    r.setArchivoPdf(rs.getBytes("archivo_pdf"));
                    r.setFecha(rs.getTimestamp("fecha"));
                    lista.add(r);
                }
            }
        }
        return lista;
    }
}
