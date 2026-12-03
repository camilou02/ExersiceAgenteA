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
 * Fecha: 03/12/2026
 *
 * @author camilo Objetivo: Clase para conexion a tabla fattening_lot
 */
public class DBFatteningLot extends DBConnection {

    public List<FatteningLot> findAll() {
        List<FatteningLot> result = new ArrayList<>();

        try {
            connect();

            String query = "select * from fattening_lot";
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                result.add(build(resultSet));
            }

            resultSet.close();

        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar los Lotes de engorde: " + e.getMessage(), e);
        } finally {
            disconnect();
        }

        return result;
    }

    public FatteningLot find(int id) {
        FatteningLot fatteningLot = null;

        try {
            connect();

            String query = "select * from fattening_lot where id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                fatteningLot = build(resultSet);
            }

            resultSet.close();
            ps.close();

        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar el Lote de engorde: " + e.getMessage(), e);
        } finally {
            disconnect();
        }

        return fatteningLot;
    }

    public void insert(FatteningLot fatteningLot) {
        try {
            connect();
            String query = "insert into fattening_lot "
                    + "(lot_code, birthdate, density, initial_number, final_number, initial_weight, line_id, shed_id) "
                    + "values (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, fatteningLot.getLotCode());
            ps.setDate(2, java.sql.Date.valueOf(fatteningLot.getBirthdate().trim()));
            ps.setInt(3, fatteningLot.getDensity());
            ps.setInt(4, fatteningLot.getInitialNumber());
            ps.setInt(5, fatteningLot.getFinalNumber());
            ps.setBigDecimal(6, fatteningLot.getInitialWeight());
            ps.setInt(7, fatteningLot.getLine().getId());
            ps.setInt(8, fatteningLot.getShed().getId());
            ps.executeUpdate();
            ps.close();

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar el Lote de engorde: " + e.getMessage(), e);
        } finally {
            disconnect();
        }
    }

    public void update(FatteningLot fatteningLot) {
        try {
            connect();
            String query = "update fattening_lot set lot_code = ?, birthdate = ?, density = ?, "
                    + "initial_number = ?, final_number = ?, initial_weight = ?, "
                    + "line_id = ?, shed_id = ? where id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, fatteningLot.getLotCode());
            ps.setDate(2, java.sql.Date.valueOf(fatteningLot.getBirthdate().trim()));
            ps.setInt(3, fatteningLot.getDensity());
            ps.setInt(4, fatteningLot.getInitialNumber());
            ps.setInt(5, fatteningLot.getFinalNumber());
            ps.setBigDecimal(6, fatteningLot.getInitialWeight());
            ps.setInt(7, fatteningLot.getLine().getId());
            ps.setInt(8, fatteningLot.getShed().getId());
            ps.setInt(9, fatteningLot.getId());
            ps.executeUpdate();
            ps.close();

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el Lote de engorde: " + e.getMessage(), e);
        } finally {
            disconnect();
        }
    }

    public void delete(int id) {
        try {
            connect();
            String query = "delete from fattening_lot where id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el Lote de engorde: " + e.getMessage(), e);
        } finally {
            disconnect();
        }
    }

    /**
     * Convierte una fila del ResultSet en un objeto FatteningLot
     */
    private FatteningLot build(ResultSet rs) throws SQLException {
        // Line y Shed solo con su id
        Line line = new Line();
        line.setId(rs.getInt("line_id"));

        Shed shed = new Shed();
        shed.setId(rs.getInt("shed_id"));

        FatteningLot lot = new FatteningLot();
        lot.setId(rs.getInt("id"));
        lot.setLotCode(rs.getString("lot_code"));
        lot.setBirthdate(rs.getString("birthdate"));
        lot.setDensity(rs.getInt("density"));
        lot.setInitialNumber(rs.getInt("initial_number"));
        lot.setFinalNumber(rs.getInt("final_number"));
        lot.setInitialWeight(rs.getBigDecimal("initial_weight"));
        lot.setLine(line);
        lot.setShed(shed);
        return lot;
    }
}
