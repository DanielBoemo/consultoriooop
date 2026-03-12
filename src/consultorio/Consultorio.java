/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package consultorio;

import model.Consulta;
import model.Exames;
import model.Medico;
import model.MinhaData;
import model.Pacientes;
import model.Receita;

/**
 *
 * @author dboemo
 */
public class Consultorio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        MinhaData data01 = new MinhaData(1,1,1);
        data01.mostradata();
        Receita rec01 =new Receita();
        Exames exm01= new Exames();
        Medico med01 =new Medico();
        med01.setNomeCompleto("Ariovaldo");
        med01.setCrm("322514");
        Pacientes pac01 = new Pacientes();
        pac01.setNomeCompleto("João");
        Consulta cons01= new Consulta();
        cons01.setPaciente(pac01);
        cons01.setMedico(med01);
        cons01.setReceita(rec01);
        cons01.setExame(exm01);
        cons01.mostraDadosConsulta();
        
    }
    
}
