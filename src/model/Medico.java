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
public class Medico {
 String nomeCompleto;
 String crm;
 String especialidade;
 String email;

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
 
 public void realizarConsulta(){
 }
 public void solicitarExame(){
 }

    void mostraDadosMedico() {
    System.out.println("Nome : "+nomeCompleto);
    System.out.println("CRM :"+crm);
    System.out.println("Especialidade :"+especialidade);
    System.out.println("Email : "+email);
    }
 
}
