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
public class Consulta {

    String data;
    String horario;
    String sala;
    String status;
    String sintomas;
    String diagnostico;
    Medico medico;
    Pacientes paciente;
    Exames exame;
    Receita receita;

    public Exames getExame() {
        return exame;
    }

    public void setExame(Exames exame) {
        this.exame = exame;
    }

    public Receita getReceita() {
        return receita;
    }

    public void setReceita(Receita receita) {
        this.receita = receita;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Pacientes getPaciente() {
        return paciente;
    }

    public void setPaciente(Pacientes paciente) {
        this.paciente = paciente;
    }

    public void mostraDadosConsulta() {
        System.out.println("Data :" + data);
        System.out.println("horario :" + horario);
        System.out.println("sala :" + sala);
        System.out.println("status :" + status);
        System.out.println("Sintomas : " + sintomas);
        System.out.println("Diagnóstico :" + diagnostico);
        medico.mostraDadosMedico();
        paciente.mostraDadosPaciente();
        receita.mostraDadosreceita();
        exame.mostraDadosExame();
    }
}
