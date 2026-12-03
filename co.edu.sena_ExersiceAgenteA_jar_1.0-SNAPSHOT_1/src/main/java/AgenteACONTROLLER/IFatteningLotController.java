package AgenteACONTROLLER;

import AgentAMODEL.FatteningLot;
import java.util.List;

/**
 * Fecha: 03/12/2026
 *
 * @author camilo Objetivo: interfaz controlador lote de engorde
 */
public interface IFatteningLotController {

    public void insert(FatteningLot fatteningLot) throws Exception;

    public void update(FatteningLot fatteningLot) throws Exception;

    public void delete(int number) throws Exception;

    public FatteningLot find(int number) throws Exception;

    public List<FatteningLot> findAll() throws Exception;
}
