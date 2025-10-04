/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package aulaDAO.Classes;

import java.util.Date;

/**
 *
 * @author cesar
 */
public class TelefonePessoa {
    int ID_Pessoa;
    String nome;
    char sexo;
    Date dataNasc;
    String nacionalidade;
    int ID_contato;
    String fone;
    int ID_pessoa;

    public int getID_Pessoa() {
        return ID_Pessoa;
    }

    public void setID_Pessoa(int ID_Pessoa) {
        this.ID_Pessoa = ID_Pessoa;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public Date getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(Date dataNasc) {
        this.dataNasc = dataNasc;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public int getID_contato() {
        return ID_contato;
    }

    public void setID_contato(int ID_contato) {
        this.ID_contato = ID_contato;
    }

    public String getFone() {
        return fone;
    }

    public void setFone(String fone) {
        this.fone = fone;
    }

    public int getID_pessoa() {
        return ID_pessoa;
    }

    public void setID_pessoa(int ID_pessoa) {
        this.ID_pessoa = ID_pessoa;
    }

    public TelefonePessoa() {
    }

    public TelefonePessoa(int ID_Pessoa, String nome, String fone) {
        this.ID_Pessoa = ID_Pessoa;
        this.nome = nome;
        this.fone = fone;
    }

    public TelefonePessoa(int ID_Pessoa, String nome, char sexo, Date dataNasc, String nacionalidade, String fone) {
        this.ID_Pessoa = ID_Pessoa;
        this.nome = nome;
        this.sexo = sexo;
        this.dataNasc = dataNasc;
        this.nacionalidade = nacionalidade;
        this.fone = fone;
    }


    
}
