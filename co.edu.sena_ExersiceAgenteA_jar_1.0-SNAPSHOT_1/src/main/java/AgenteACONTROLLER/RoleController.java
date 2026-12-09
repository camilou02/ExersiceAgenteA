/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AgenteACONTROLLER;

import AgentAMODEL.Role;

import co.edu.sena.exersiceagentea.persistence.RolFacade;
import java.util.List;

/**
 * Fecha: 26 / 11 / 2026
 * @author camilo
 * Objetivo: controlador rol
 */
public class RoleController implements IRoleController{

    private RolFacade rolefacade = new RolFacade();
    
    @Override
    public Role find(int id) throws Exception {
         if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        return rolefacade.find(id);
    }

    @Override
    public List<Role> findAll() throws Exception {
        return rolefacade.findAll();
    }    
}
