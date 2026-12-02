/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.db;

import AgentAMODEL.FatteningLot;
import AgentAMODEL.Line;
import AgentAMODEL.Shed;
import Utils.MessageUtils;
import static co.edu.sena.exerciseagentea.db.DBConnection.connection;
import static co.edu.sena.exerciseagentea.db.DBConnection.statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Fecha: 02/12/2026
 * @author camilo
 * Objetivo: Clase para conexion a tabla fattening_lot
 */
public class DBFatteningLot extends DBConnection {

    public List<FatteningLot> findAll() {
        List<FatteningLot> result = new ArrayList<>();
        try {
            connect();
            String query = "select * from fatting_lot";
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                result.add(build(resultSet));
            }

            resultSet.close();

        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar los Lotes de engorde " + e.getMessage());
        } finally {
            disconnect();
        }

        return result;
    }

    public FatteningLot find(int id) {
        FatteningLot fattingLot = null;
        try {
            connect();
            String query = "select * from fatting_lot where id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                fattingLot = build(resultSet);
            }

            resultSet.close();
            ps.close();

        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar el Lote de engorde " + e.getMessage());
        } finally {
            disconnect();
        }

        return fattingLot;
    }

    public void insert(FatteningLot fattingLot) {
        try {
            connect();
            String query = "insert into fatting_lot "
                    + "(lot_code, birthdate, density, initial_number, final_number, initial_weight, line_id, shed_id) "
                    + "values (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, fattingLot.getLot_code());
            ps.setDate(2, new java.sql.Date(fattingLot.getBirthday().getTime()));
            ps.setInt(3, fattingLot.getDensity());
            ps.setInt(4, fattingLot.getInitial_number());
            ps.setInt(5, fattingLot.getFinal_number());
            ps.setDouble(6, fattingLot.getInitial_weight());
            ps.setInt(7, fattingLot.getLine().getId());
            ps.setInt(8, fattingLot.getShed().getId());
            ps.executeUpdate();
            ps.close();

        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al insertar el Lote de engorde " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public void update(FatteningLot fattingLot) {
        try {
            connect();
            String query = "update fatting_lot set lot_code = ?, birthdate = ?, density = ?, "
                    + "initial_number = ?, final_number = ?, initial_weight = ?, "
                    + "line_id = ?, shed_id = ? where id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, fattingLot.getLot_code());
            ps.setDate(2, new java.sql.Date(fattingLot.getBirthday().getTime()));
            ps.setInt(3, fattingLot.getDensity());
            ps.setInt(4, fattingLot.getInitial_number());
            ps.setInt(5, fattingLot.getFinal_number());
            ps.setDouble(6, fattingLot.getInitial_weight());
            ps.setInt(7, fattingLot.getLine().getId());
            ps.setInt(8, fattingLot.getShed().getId());
            ps.setInt(9, fattingLot.getId());
            ps.executeUpdate();
            ps.close();

        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al actualizar el Lote de engorde " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public void delete(int id) {
        try {
            connect();
            String query = "delete from fatting_lot where id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();

        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al eliminar el Lote de engorde " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    /**
     * Convierte una fila del ResultSet en un objeto FattingLot
     */
    private FatteningLot build(ResultSet rs) throws SQLException {
        // Line y Shed solo con su id (no se abre otra conexión aquí
        // porque la conexión es compartida y se cerraría a mitad del ciclo)
        Line line = new Line();
        line.setId(rs.getInt("line_id"));

        Shed shed = new Shed();
        shed.setId(rs.getInt("shed_id"));

        FatteningLot lot = new FatteningLot();
        lot.setId(rs.getInt("id"));
        lot.setLot_code(rs.getString("lot_code"));
        lot.setBirthday(rs.getDate("birthdate"));
        lot.setDensity(rs.getInt("density"));
        lot.setInitial_number(rs.getInt("initial_number"));
        lot.setFinal_number(rs.getInt("final_number"));
        lot.setInitial_weight(rs.getDouble("initial_weight"));
        lot.setLine(line);
        lot.setShed(shed);
        return lot;
    }
}