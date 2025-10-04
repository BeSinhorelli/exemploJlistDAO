/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package aulaDAO.Classes;

/**
 *
 * @author cesar
 */
public class Telefone {
    
    int ID_contato;
    String fone;
    int ID_pessoa;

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

    public Telefone() {
    }

    public Telefone(String fone, int ID_pessoa) {
        this.fone = fone;
        this.ID_pessoa = ID_pessoa;
    }
    

    public Telefone(int ID_contato, String fone, int ID_pessoa) {
        this.ID_contato = ID_contato;
        this.fone = fone;
        this.ID_pessoa = ID_pessoa;
    }
    
    
    
}
