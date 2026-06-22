package com.example.crudbd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAOImpl implements PacienteDAO {

    @Override
    public void insertar(Paciente p) {
        String sql =
                "INSERT INTO pacientes VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getCedula());
            ps.setString(2, p.getNombres());
            ps.setString(3, p.getApellidos());
            ps.setDate(4, p.getFecha_nac());
            ps.setString(5, p.getGenero());
            ps.setString(6, p.getTelefono());
            ps.setString(7, p.getEmail());
            ps.setString(8, p.getTipoSangre());
            ps.setString(9, p.getAlergias());
            ps.setBoolean(10, p.isActivo());

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public List<Paciente> listar() throws SQLException {
        List<Paciente> lista = new ArrayList<>();

        String sql =
                "SELECT * FROM pacientes ORDER BY apellidos";

        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while(rs.next()) {

                Paciente p = new Paciente(
                        rs.getString("cedula"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getDate("fecha_nac"),
                        rs.getString("genero"),
                        rs.getString("telefono"),
                        rs.getString("email"),
                        rs.getString("tipo_sangre"),
                        rs.getString("alergias"),
                        rs.getBoolean("activo")
                );

                lista.add(p);
            }
        }

        return lista;
    }

    @Override
    public void actualizar(Paciente p) throws SQLException {
        String sql =
                "UPDATE pacientes SET " +
                        "nombres=?, apellidos=?, fecha_nac=?, genero=?, " +
                        "telefono=?, email=?, tipo_sangre=?, alergias=?, activo=? " +
                        "WHERE cedula=?";

        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombres());
            ps.setString(2, p.getApellidos());
            ps.setDate(3, p.getFecha_nac());
            ps.setString(4, p.getGenero());
            ps.setString(5, p.getTelefono());
            ps.setString(6, p.getEmail());
            ps.setString(7, p.getTipoSangre());
            ps.setString(8, p.getAlergias());
            ps.setBoolean(9, p.isActivo());
            ps.setString(10, p.getCedula());

            ps.executeUpdate();
        }

    }

    @Override
    public void eliminar(String cedula) throws SQLException {
        String sql =
                "DELETE FROM pacientes WHERE cedula=?";

        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cedula);

            ps.executeUpdate();
        }

    }

    @Override
    public Paciente buscarPorCedula(String cedula) throws SQLException {

        String sql =
                "SELECT * FROM pacientes WHERE cedula=?";

        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cedula);

            try(ResultSet rs = ps.executeQuery()) {

                if(rs.next()) {

                    return new Paciente(
                            rs.getString("cedula"),
                            rs.getString("nombres"),
                            rs.getString("apellidos"),
                            rs.getDate("fecha_nac"),
                            rs.getString("genero"),
                            rs.getString("telefono"),
                            rs.getString("email"),
                            rs.getString("tipo_sangre"),
                            rs.getString("alergias"),
                            rs.getBoolean("activo")
                    );
                }
            }
        }

        return null;

    }

}
