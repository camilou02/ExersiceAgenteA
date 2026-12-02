/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AgenteACONTROLLER;

import AgentAMODEL.FatteningLot;
import co.edu.sena.exerciseagentea.db.DBFatteningLot;
import java.util.List;

/**
 * Fecha: 02/12/2026
 *
 * @author camilo Objetivo: controlador lote de engorde
 */
public class FattingLotController implements IFattening_lotController {

    private DBFatteningLot dbFattingLot = new DBFatteningLot();

    @Override
    public void insert(FatteningLot fattingLot) throws Exception {

        dbFattingLot.insert(fattingLot);
    }

    @Override
    public void update(FatteningLot fattingLot) throws Exception {
        if (fattingLot == null) {
            throw new Exception("El lote de engorde está vacío");
        }

        if (fattingLot.getId() == 0) {
            throw new Exception("El Id es obligatorio");
        }

        FatteningLot lotExist = find(fattingLot.getId());
        if (lotExist == null) {
            throw new Exception("No existe el registro a actualizar");
        }

        dbFattingLot.update(fattingLot);
    }

    @Override
    public void delete(int number) throws Exception {
        if (number == 0) {
            throw new Exception("El Id es obligatorio");
        }

        FatteningLot lotExist = find(number);
        if (lotExist == null) {
            throw new Exception("No existe el registro a eliminar");
        }

        dbFattingLot.delete(number);
    }

    @Override
    public FatteningLot find(int number) throws Exception {
        if (number == 0) {
            throw new Exception("El Id es obligatorio");
        }

        return dbFattingLot.find(number);
    }

    @Override
    public List<FatteningLot> findAll() throws Exception {
        return dbFattingLot.findAll();
    }

}
