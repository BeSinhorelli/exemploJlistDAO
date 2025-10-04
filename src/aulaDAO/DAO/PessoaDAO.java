/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package aulaDAO.DAO;

import aulaDAO.Classes.Pessoa;
import aulaDAO.Util.ConexaoAulaDAO;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PessoaDAO {

private Connection conn;

    public PessoaDAO() throws ErpDAOException{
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
            String SQL = "SELECT * FROM pessoas ORDER BY nome";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();

            ArrayList Agenda = new ArrayList();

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
              
              Agenda.add(new Pessoa(ID_Pessoa, nome, sexo, dataNasc, nacionalidade)); 
              
            }

            return Agenda;

        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao listar agenda " + sqle);
        }
        finally{
           ConexaoAulaDAO.close(connL,ps);
        }
    }

    public void inserir(Pessoa pessoa) throws ErpDAOException {         
        PreparedStatement ps = null;
        Connection connL = null;        
        if (pessoa == null){
            throw new ErpDAOException("O objeto pessoa não pode ser nulo.");
        }
        try{
            String SQL = "INSERT INTO pessoas (nome, sexo, dataNasc, nacionalidade) " +
                    "values (?,?,?,?)";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);           
            ps.setString(1, pessoa.getNome());
            ps.setString(2, Character.toString(pessoa.getSexo()));
            java.util.Date dataJAVA = pessoa.getDataNasc();  // Data da classe Java Util
            java.sql.Date dataSQL = new java.sql.Date(dataJAVA.getTime()); // Data da classe SQL
            ps.setDate(3, dataSQL);
	    ps.setString(4, pessoa.getNacionalidade());
            ps.executeUpdate();

        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao inserir uma novos pessoa " + sqle);
        }
        finally{
           ConexaoAulaDAO.close(connL,ps);
        }
    }
    
    public void atualizar(Pessoa pessoa) throws ErpDAOException {
        PreparedStatement ps = null;
        Connection connL = null;
        if (pessoa == null){
            throw new ErpDAOException("O objeto pessoa não pode ser nulo.");
        }

        try{
            String SQL = "UPDATE pessoas set nome=?, sexo=?, dataNasc=?, nacionalidade=? WHERE ID_Pessoa=?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL); 
            ps.setString(1, pessoa.getNome());
            ps.setString(2, Character.toString(pessoa.getSexo()));
            java.util.Date dataJAVA = pessoa.getDataNasc();  // Data da classe Java Util
            java.sql.Date dataSQL = new java.sql.Date(dataJAVA.getTime()); // Data da classe SQL
            ps.setDate(3, dataSQL);
            ps.setString(4, pessoa.getNacionalidade());
            ps.setInt(5, pessoa.getID_Pessoa());
            ps.executeUpdate();

        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao editar pessoa " + sqle);
        }
        finally{
           ConexaoAulaDAO.close(connL,ps);
        }
    }

  
    public Pessoa procurar(int codigo) throws ErpDAOException {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;

        try{
            String SQL = "SELECT ID_Pessoa, nome, sexo, dataNasc, nacionalidade FROM pessoas WHERE ID_Pessoa = ?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);
            ps.setInt(1, codigo);
            rs = ps.executeQuery();
            Pessoa pessoa = new Pessoa();
            pessoa = null;
            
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
              
              pessoa = new Pessoa(ID_Pessoa, nome, sexo, dataNasc, nacionalidade); 
              
            }
            
            return pessoa;
            
        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao procurar pessoa " + sqle);
        }
        finally{
          // ConexaoAulaDAO.close(connL,ps);
        }
    }   
    
    public void excluir(Pessoa pessoa) throws ErpDAOException {
        PreparedStatement ps = null;
        Connection connL = null;
        if (pessoa == null){
            throw new ErpDAOException("O objeto pessoa não pode ser nulo.");
        }

        try{
            String SQL = "DELETE FROM pessoas WHERE ID_Pessoa=?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, pessoa.getID_Pessoa());
            ps.executeUpdate();
        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao excluir pessoa " + sqle);
        }
        finally{
          ConexaoAulaDAO.close(connL,ps);
        }
    }
    
}