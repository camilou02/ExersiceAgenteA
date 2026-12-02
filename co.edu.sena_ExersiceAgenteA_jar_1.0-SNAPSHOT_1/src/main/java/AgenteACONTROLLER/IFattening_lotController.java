/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package AgenteACONTROLLER;

import AgentAMODEL.FatteningLot;
import java.util.List;

/**
 *
 * @author Aprendiz
 */
public interface IFattening_lotController {
    
    public void insert(FatteningLot fattinglot) throws Exception;
    public void update(FatteningLot fattingLot) throws Exception;
    public void delete(int id) throws Exception;
    public FatteningLot find(int id) throws Exception;
    public List<FatteningLot> findAll() throws Exception;

}
