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
public class Exames {
    String nome;
    String tipo;
    String dataRealização;
    String resultado;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDataRealização() {
        return dataRealização;
    }

    public void setDataRealização(String dataRealização) {
        this.dataRealização = dataRealização;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    void mostraDadosExame() {
        System.out.println("nome :"+nome);
    }
            
}
