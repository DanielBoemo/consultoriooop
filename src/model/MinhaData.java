/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author dboemo
 */
public class MinhaData {
   public int dia;
   public int mes;
   public int ano;

    public MinhaData(int i, int i0, int i1) {
    this.dia=i;
    this.mes=i0;
    this.ano=i1;
    }  
    public void MinhaData(){
    this.dia=0;
    this.mes=0;
    this.ano=0;
    }

    
    public void mostradata(){
        System.out.println(this.dia+"/"+this.mes+"/"+this.ano);
    }
}
