package com.clinica.dao;

import com.clinica.modelos.Paciente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.clinica.conexion.ConexionMySQL;

public class PacienteDAO {

    public void crear(Paciente p) throws SQLException {
        String sql = "INSERT INTO pacientes (ci, nombre, fecha_nacimiento, sexo, telefono, email, direccion) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getCi());
            ps.setString(2, p.getNombre());
            ps.setDate(3, p.getFechaNacimiento());
            ps.setString(4, p.getSexo());
            ps.setString(5, p.getTelefono());
            ps.setString(6, p.getEmail());
            ps.setString(7, p.getDireccion());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setId(rs.getInt(1));
            }
        }
    }

    public void actualizar(Paciente p) throws SQLException {
        String sql = "UPDATE pacientes SET ci=?, nombre=?, fecha_nacimiento=?, sexo=?, telefono=?, email=?, direccion=? WHERE id=?";
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getCi());
            ps.setString(2, p.getNombre());
            ps.setDate(3, p.getFechaNacimiento());
            ps.setString(4, p.getSexo());
            ps.setString(5, p.getTelefono());
            ps.setString(6, p.getEmail());
            ps.setString(7, p.getDireccion());
            ps.setInt(8, p.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM pacientes WHERE id=?";
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Paciente obtenerPorId(int id) throws SQLException {
        String sql = "SELECT * FROM pacientes WHERE id=?";
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Paciente p = new Paciente();
                    p.setId(rs.getInt("id"));
                    p.setCi(rs.getString("ci"));
                    p.setNombre(rs.getString("nombre"));
                    p.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
                    p.setSexo(rs.getString("sexo"));
                    p.setTelefono(rs.getString("telefono"));
                    p.setEmail(rs.getString("email"));
                    p.setDireccion(rs.getString("direccion"));
                    return p;
                }
                return null;
            }
        }
    }

    public List<Paciente> buscar(String filtro) throws SQLException {
        String sql = "SELECT * FROM pacientes WHERE nombre LIKE ? OR ci LIKE ? ORDER BY nombre";
        List<Paciente> lista = new ArrayList<>();
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            String f = "%" + filtro + "%";
            ps.setString(1, f);
            ps.setString(2, f);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Paciente p = new Paciente();
                    p.setId(rs.getInt("id"));
                    p.setCi(rs.getString("ci"));
                    p.setNombre(rs.getString("nombre"));
                    p.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
                    p.setSexo(rs.getString("sexo"));
                    p.setTelefono(rs.getString("telefono"));
                    p.setEmail(rs.getString("email"));
                    p.setDireccion(rs.getString("direccion"));
                    lista.add(p);
                }
            }
        }
        return lista;
    }
}
