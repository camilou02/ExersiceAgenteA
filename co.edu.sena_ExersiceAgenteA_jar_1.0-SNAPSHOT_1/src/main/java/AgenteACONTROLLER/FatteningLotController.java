/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AgenteACONTROLLER;

import AgentAMODEL.FatteningLot;
import co.edu.sena.exerciseagentea.db.DBFatteningLot;
import java.math.BigDecimal;
import java.util.List;

/**
 * Fecha: 02/12/2026
 *
 * @author camilo Objetivo: controlador lote de engorde
 */
public class FatteningLotController implements IFatteningLotController {

    private DBFatteningLot dbFatteningLot = new DBFatteningLot();

    @Override
    public void insert(FatteningLot fatteningLot) throws Exception {
        if (fatteningLot == null) {
            throw new Exception("El lote de engorde está vacío");
        }

        if (fatteningLot.getLotCode() == null
                || fatteningLot.getLotCode().trim().isEmpty()) {
            throw new Exception("El código del lote es obligatorio");
        }

        validateDate(fatteningLot.getBirthdate());

        if (fatteningLot.getDensity() <= 0) {
            throw new Exception("La densidad debe ser mayor a 0");
        }

        if (fatteningLot.getInitialNumber() <= 0) {
            throw new Exception("El número inicial debe ser mayor a 0");
        }

        if (fatteningLot.getFinalNumber() < 0) {
            throw new Exception("El número final no puede ser negativo");
        }

        if (fatteningLot.getFinalNumber() > fatteningLot.getInitialNumber()) {
            throw new Exception("El número final no puede ser mayor al inicial");
        }

        if (fatteningLot.getInitialWeight() == null
                || fatteningLot.getInitialWeight().compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("El peso inicial debe ser mayor a 0");
        }

        if (fatteningLot.getLine() == null || fatteningLot.getLine().getId() <= 0) {
            throw new Exception("La línea es obligatoria");
        }

        if (fatteningLot.getShed() == null || fatteningLot.getShed().getId() <= 0) {
            throw new Exception("El galpón es obligatorio");
        }

        dbFatteningLot.insert(fatteningLot);
    }

    @Override
    public void update(FatteningLot fatteningLot) throws Exception {
        if (fatteningLot == null) {
            throw new Exception("El lote de engorde está vacío");
        }

        if (fatteningLot.getId() <= 0) {
            throw new Exception("El Id es obligatorio");
        }

        if (fatteningLot.getLotCode() == null
                || fatteningLot.getLotCode().trim().isEmpty()) {
            throw new Exception("El código del lote es obligatorio");
        }

        validateDate(fatteningLot.getBirthdate());

        if (fatteningLot.getDensity() <= 0) {
            throw new Exception("La densidad debe ser mayor a 0");
        }

        if (fatteningLot.getInitialNumber() <= 0) {
            throw new Exception("El número inicial debe ser mayor a 0");
        }

        if (fatteningLot.getFinalNumber() < 0) {
            throw new Exception("El número final no puede ser negativo");
        }

        if (fatteningLot.getFinalNumber() > fatteningLot.getInitialNumber()) {
            throw new Exception("El número final no puede ser mayor al inicial");
        }

        if (fatteningLot.getInitialWeight() == null
                || fatteningLot.getInitialWeight().compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("El peso inicial debe ser mayor a 0");
        }

        if (fatteningLot.getLine() == null || fatteningLot.getLine().getId() <= 0) {
            throw new Exception("La línea es obligatoria");
        }

        if (fatteningLot.getShed() == null || fatteningLot.getShed().getId() <= 0) {
            throw new Exception("El galpón es obligatorio");
        }

        // verificar existencia del lote a actualizar
        FatteningLot lotExist = find(fatteningLot.getId());
        if (lotExist == null) {
            throw new Exception("No existe el registro a actualizar");
        }

        dbFatteningLot.update(fatteningLot);
    }

    @Override
    public void delete(int number) throws Exception {
        if (number <= 0) {
            throw new Exception("El Id es obligatorio");
        }

        // verificar existencia del lote a eliminar
        FatteningLot lotExist = find(number);
        if (lotExist == null) {
            throw new Exception("No existe el registro a eliminar");
        }

        dbFatteningLot.delete(number);
    }

    @Override
    public FatteningLot find(int number) throws Exception {
        if (number <= 0) {
            throw new Exception("El Id es obligatorio");
        }

        return dbFatteningLot.find(number);
    }

    @Override
    public List<FatteningLot> findAll() throws Exception {
        return dbFatteningLot.findAll();
    }

    // La fecha es un String, se valida que tenga formato yyyy-MM-dd
    private void validateDate(String birthdate) throws Exception {
        if (birthdate == null || "".equals(birthdate.trim())) {
            throw new Exception("La fecha de nacimiento es obligatoria");
        }

        try {
            java.sql.Date.valueOf(birthdate.trim());
        } catch (IllegalArgumentException e) {
            throw new Exception("La fecha de nacimiento debe tener el formato yyyy-MM-dd");
        }
    }
}
