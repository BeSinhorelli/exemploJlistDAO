/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package aulaDAO.DAO;

import aulaDAO.Classes.Telefone;
import aulaDAO.Util.ConexaoAulaDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author cesar
 */
public class TelefoneDAO {

private Connection conn;

    public TelefoneDAO() throws ErpDAOException{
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
            String SQL = "SELECT * FROM telefone";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            rs = ps.executeQuery();

            ArrayList Contatos = new ArrayList();

            while( rs.next()){
              int ID_contato = rs.getInt("ID_contato");
              String fone = rs.getString("Fone");
              int ID_Pessoa = rs.getInt("ID_Pessoa");
              
              Contatos.add(new Telefone(ID_contato, fone, ID_Pessoa)); 
              
            }

            return Contatos;

        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao listar contatos " + sqle);
        }
        finally{
           ConexaoAulaDAO.close(connL,ps);
        }
    }
    
   public ArrayList procurar (int codigo) throws ErpDAOException {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;

        try{
            String SQL = "SELECT * FROM telefones WHERE ID_Pessoa = ?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, codigo);
            rs = ps.executeQuery();

            ArrayList Contatos = new ArrayList();

            while( rs.next()){
              int ID_contato = rs.getInt("ID_contato");
              String fone = rs.getString("Fone");
              int ID_Pessoa = rs.getInt("ID_Pessoa");
              
              Contatos.add(new Telefone(ID_contato, fone, ID_Pessoa)); 
              
            }

            return Contatos;

        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao listar contatos " + sqle);
        }

    }
          
          
 public void inserir(Telefone telefone) throws ErpDAOException {         
        PreparedStatement ps = null;
        Connection connL = null;        
        if (telefone == null){
            throw new ErpDAOException("O objeto telefone não pode ser nulo.");
        }
        try{
            String SQL = "INSERT INTO telefones (Fone, ID_Pessoa) " +
                    "values (?,?)";
            connL = this.conn;
            ps = connL.prepareStatement(SQL);           
            ps.setString(1, telefone.getFone());
            ps.setInt(2, telefone.getID_pessoa());
            ps.executeUpdate();

        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao inserir um novo Fone " + sqle);
        }
        finally{
           ConexaoAulaDAO.close(connL,ps);
        }
    } 
 
  public void atualizar(Telefone telefone) throws ErpDAOException {
        PreparedStatement ps = null;
        Connection connL = null;
        if (telefone == null){
            throw new ErpDAOException("O objeto telefone não pode ser nulo.");
        }

        try{
            String SQL = "UPDATE telefones set Fone=? WHERE ID_Contato = ?";
            connL = this.conn;
            ps = connL.prepareStatement(SQL); 
            ps.setString(1, telefone.getFone());
            ps.setInt(2, telefone.getID_contato());
            ps.executeUpdate();

        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao editar telefone " + sqle);
        }
        finally{
           ConexaoAulaDAO.close(connL,ps);
        }
    }
  
  public void excluir(Telefone telefone) throws ErpDAOException {
        PreparedStatement ps = null;
        Connection connL = null;
        if (telefone == null){
            throw new ErpDAOException("O objeto pessoa não pode ser nulo.");
        }

        try{
            String SQL = "DELETE FROM telefones WHERE ID_contato=?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, telefone.getID_contato());
            ps.executeUpdate();
        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao excluir telefone " + sqle);
        }
        finally{
          ConexaoAulaDAO.close(connL,ps);
        }
    }
  
  
public Telefone buscar (int codcontato) throws ErpDAOException {
        PreparedStatement ps = null;
        Connection connL = null;
        ResultSet rs = null;
        Telefone telefone = new Telefone();
        try{
            String SQL = "SELECT * FROM telefones WHERE ID_contato = ?";
            connL = this.conn;

            ps = connL.prepareStatement(SQL);
            ps.setInt(1, codcontato);
            rs = ps.executeQuery();
            telefone = null;
            while( rs.next()){
                  int ID_contato = rs.getInt("ID_contato");
                  String fone = rs.getString("Fone");
                  int ID_Pessoa = rs.getInt("ID_Pessoa");
                  telefone = (new Telefone(ID_contato, fone, ID_Pessoa)); 
            } 

            return telefone;
            
        }catch(SQLException sqle){
           throw new ErpDAOException("Erro ao listar contatos " + sqle);
        }
    }
    
}
