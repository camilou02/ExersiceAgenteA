/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package AgenteACONTROLLER;


import AgentAMODEL.Line;
import java.util.List;

/**
 * Fecha: 29/10/2026
 * @author afescobarv
 * Objetivo: interface controlador linea
 */
public interface ILineController {
    public void insert(Line line) throws Exception;
    public void update(Line line) throws Exception;
    public void delete(int id) throws Exception;
    public Line find(int id) throws Exception;
    public List<Line> findAll() throws Exception;
}
