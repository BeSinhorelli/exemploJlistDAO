package aulagui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import aulaDAO.Classes.Pessoa;
import aulaDAO.Classes.Telefone;
import aulaDAO.Classes.TelefonePessoa;
import aulaDAO.DAO.ErpDAOException;
import aulaDAO.DAO.PessoaDAO;
import java.util.ArrayList;

public class AulaGUI extends JFrame {
    public AulaGUI(){       
        setTitle("Trabalhando com caixa de opção");
        setSize(400,200);
        setLocation(100,50);
        setResizable(true);
        getContentPane().setLayout(new GridLayout(2,2));
        DefaultListModel Valores = new DefaultListModel ();
        ArrayList <Pessoa> Agenda = new ArrayList<Pessoa> ();

        try {
            PessoaDAO PDAO = new PessoaDAO();
            Agenda = PDAO.listar();
        } catch (ErpDAOException ex) {
            System.out.println("problema") ;
        }
       
        for (int i = 0 ; i < Agenda.size(); i++){
              Valores.addElement(Agenda.get(i).getNome()); 
        }
       

        JList Lista = new JList(Valores);
        JScrollPane painel = new JScrollPane(Lista);
        getContentPane().add(painel);
    }
    public static void main(String[] args) {
    JFrame janela = new AulaGUI();
    janela.setVisible(true);
    WindowListener x = new WindowAdapter()
    {
        public void windowClosing(WindowEvent e){
            System.exit(0);
        }
    };
    janela.addWindowListener(x);
    }
}