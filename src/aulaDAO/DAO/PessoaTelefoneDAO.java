/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package aulaDAO.DAO;


import aulaDAO.Classes.TelefonePessoa;
import aulaDAO.Util.ConexaoAulaDAO;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author cesar
 */
public class PessoaTelefoneDAO {
    
    private Connection conn;

    public PessoaTelefoneDAO() throws ErpDAOException{
        try{
            this.conn = ConexaoAulaDAO.getConnection();
        }catch(Exception e){
            throw new ErpDAOException("Erro de conexão: " + ":\n" + e.getMessage());
        }
    }

    public ArrayList listar() throws ErpDAOException {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;

        try{
            String SQL = "SELECT pessoas.ID_Pessoa, pessoas.nome, pessoas.sexo, pessoas.dataNasc, pessoas.nacionalidade, telefones.Fone FROM pessoas, telefones WHERE pessoas.ID_Pessoa = telefones.ID_Pessoa ORDER BY nome";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();

            ArrayList AgendaCompleta = new ArrayList();

            while( rs.next()){
              
              int ID_Pessoa = rs.getInt("ID_Pessoa");
              String nome = rs.getString("nome");
              char sexo;
              if (rs.getString("sexo") == null) {
                    sexo =' ' ;
                }
              else {
                    sexo = (rs.getString("sexo")).charAt(0);
                }
              Date dataNasc = rs.getDate("dataNasc");
              String nacionalidade = rs.getString("nacionalidade");
              String Fone = rs.getString("Fone");
              
              AgendaCompleta.add(new TelefonePessoa(ID_Pessoa, nome, sexo, dataNasc, nacionalidade, Fone)); 
              
            }

            return AgendaCompleta;

        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao listar agenda completa " + sqle);
        }
        finally{
           ConexaoAulaDAO.close(connL,ps);
        }
    }

}
