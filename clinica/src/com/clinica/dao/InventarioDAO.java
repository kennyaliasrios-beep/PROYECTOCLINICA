package com.clinica.dao;

import com.clinica.modelos.Inventario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.clinica.conexion.ConexionMySQL;

public class InventarioDAO {

    public void crear(Inventario i) throws SQLException {
        String sql = "INSERT INTO inventario (nombre, descripcion, cantidad, stock_minimo) VALUES (?, ?, ?, ?)";
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, i.getNombre());
            ps.setString(2, i.getDescripcion());
            ps.setInt(3, i.getCantidad());
            ps.setInt(4, i.getStockMinimo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) i.setId(rs.getInt(1));
            }
        }
    }

    public List<Inventario> listarTodos() throws SQLException {
        String sql = "SELECT * FROM inventario ORDER BY nombre";
        List<Inventario> lista = new ArrayList<>();
        try (Connection cn = ConexionMySQL.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Inventario it = new Inventario();
                it.setId(rs.getInt("id"));
                it.setNombre(rs.getString("nombre"));
                it.setDescripcion(rs.getString("descripcion"));
                it.setCantidad(rs.getInt("cantidad"));
                it.setStockMinimo(rs.getInt("stock_minimo"));
                lista.add(it);
            }
        }
        return lista;
    }
}
