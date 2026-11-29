package com.example.examen.Repository;

import com.example.examen.Conexion.ConexionBD;
import com.example.examen.Model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepositorioEquipoGaming {

    public boolean insertar(EquipoGaming equipoGaming, String rutCliente) throws SQLException {
        String sql = "INSERT INTO EquipoGaming (uid, marca, modelo, anioAdquisicion, horasUso, ram, gpu, tipoVolante, cantPedales, generacion, almacenamiento, rut,tipo) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, equipoGaming.getUid());
            ps.setString(2, equipoGaming.getMarca());
            ps.setString(3, equipoGaming.getModelo());
            ps.setInt(4, equipoGaming.getAnioAdquisicion());
            ps.setInt(5, equipoGaming.getHorasUso());
            ps.setString(13, equipoGaming.getTipo());

            if (equipoGaming instanceof PCGamer pc) {
                ps.setInt(6, pc.getMemoriaRam());
                ps.setBoolean(7, pc.isTieneGPU());
                ps.setNull(8, Types.BOOLEAN);
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.INTEGER);
            } else if (equipoGaming instanceof Consola c) {
                ps.setNull(6, Types.INTEGER);
                ps.setNull(7, Types.BOOLEAN);
                ps.setNull(8, Types.BOOLEAN);
                ps.setNull(9, Types.INTEGER);
                ps.setInt(10, c.getGeneracion());
                ps.setInt(11, c.getAlmacenamiento());
            } else if (equipoGaming instanceof SimuladorRacing s) {
                ps.setNull(6, Types.INTEGER);
                ps.setNull(7, Types.BOOLEAN);
                ps.setBoolean(8, s.isTipoVolante());
                ps.setInt(9, s.getCantidadPedales());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.INTEGER);
            }

            ps.setString(12, rutCliente);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizar(EquipoGaming equipoGaming) throws SQLException {
        String sql = "UPDATE EquipoGaming SET marca = ?, modelo = ?, anioAdquisicion = ?, horasUso = ?, ram = ?, gpu = ?, tipoVolante = ?, cantPedales = ?, generacion = ?, almacenamiento = ?, tipo = ?, rut = ? WHERE uid = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, equipoGaming.getMarca());
            ps.setString(2, equipoGaming.getModelo());
            ps.setInt(3, equipoGaming.getAnioAdquisicion());
            ps.setInt(4, equipoGaming.getHorasUso());
            ps.setString(12, equipoGaming.getRut());
            ps.setString(11, equipoGaming.getTipo());

            if (equipoGaming instanceof PCGamer pc) {
                ps.setInt(5, pc.getMemoriaRam());
                ps.setBoolean(6, pc.isTieneGPU());
                ps.setNull(7, Types.BOOLEAN);
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.INTEGER);
            } else if (equipoGaming instanceof Consola c) {
                ps.setNull(5, Types.INTEGER);
                ps.setNull(6, Types.BOOLEAN);
                ps.setNull(7, Types.BOOLEAN);
                ps.setNull(8, Types.INTEGER);
                ps.setInt(9, c.getGeneracion());
                ps.setInt(10, c.getAlmacenamiento());
            } else if (equipoGaming instanceof SimuladorRacing s) {
                ps.setNull(5, Types.INTEGER);
                ps.setNull(6, Types.BOOLEAN);
                ps.setBoolean(7, s.isTipoVolante());
                ps.setInt(8, s.getCantidadPedales());
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.INTEGER);
            }

            ps.setInt(13, equipoGaming.getUid());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(EquipoGaming equipoGaming) throws SQLException {
        String sql = "DELETE FROM EquipoGaming WHERE uid = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, equipoGaming.getUid());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<EquipoGaming> cargar() throws SQLException {
        List<EquipoGaming> equipoGamings = new ArrayList<>();
        String sql = "SELECT e.*, c.nombre, c.apellido, c.telefono " +
                "FROM EquipoGaming e JOIN clientes c ON e.rut = c.rut";

        try (Connection conn = ConexionBD.getConnection();
             Statement ps = conn.createStatement();
             ResultSet res = ps.executeQuery(sql)) {

            while (res.next()) {
                int id = res.getInt("uid");
                String marca = res.getString("marca");
                String modelo = res.getString("modelo");
                int anioAdquisicion = res.getInt("anioAdquisicion");
                int horasUso = res.getInt("horasUso");
                String tipo = res.getString("tipo");

                EquipoGaming equipo;
                if (tipo.equals("PcGamer")) {
                    int ram = res.getInt("ram");
                    boolean tieneGPU = res.getBoolean("gpu");
                    equipo = new PCGamer(marca, modelo, anioAdquisicion, horasUso, tipo, ram, tieneGPU);
                } else if (tipo.equals("Consola")) {
                    int gen = res.getInt("generacion");
                    int almacenamiento = res.getInt("almacenamiento");
                    equipo = new Consola(marca, modelo, anioAdquisicion, horasUso, tipo, gen, almacenamiento);
                } else {
                    int cantidadPedales = res.getInt("cantPedales");
                    boolean tipoVolante = res.getBoolean("tipoVolante");
                    equipo = new SimuladorRacing(marca, modelo, anioAdquisicion, horasUso, tipo, tipoVolante, cantidadPedales);
                }

                equipo.setUid(id);

                equipo.setCliente(new Cliente(
                        res.getString("rut"),
                        res.getString("apellido"),
                        res.getString("nombre"),
                        res.getInt("telefono"),
                        new ArrayList<>()));
                equipoGamings.add(equipo);
            }
        }
        return equipoGamings;
    }
}