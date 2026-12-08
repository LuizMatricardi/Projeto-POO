/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Acessorio;

/**
 *
 * @author Aluno
 */
 
public class AcessorioDAO {
    public void create(Acessorio a){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "INSERT INTO acessorio(nome, valor) VALUES(?, ?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, a.getNome());
            stmt.setDouble(2, a.getValor());
            
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null,"Acessorio Cadastrado com Sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao cadastrar Acessorio: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    public ArrayList<Acessorio> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Acessorio> listaAcessorio = new ArrayList();
        
        try{
            String query = "SELECT * FROM acessorio";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                Acessorio a = new Acessorio();
                a.setIdAcessorio(rs.getInt("id_acessorio"));
                a.setNome(rs.getString("nome"));
                a.setValor(rs.getDouble("valor"));
                
                listaAcessorio.add(a);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao consultar Acessorio: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaAcessorio;
    }
    public Acessorio read(int id){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try{
            String query = "SELECT * FROM acessorio WHERE id_acessorio = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                Acessorio a = new Acessorio();
                a.setIdAcessorio(rs.getInt("id_acessorio"));
                a.setNome(rs.getString("nome"));
                a.setValor(rs.getDouble("valor"));
                
                return a;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao buscar Acessorio: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
        
    }
    public void update(Acessorio a){
        Connection con = Conexao.getConexao();
        PreparedStatement  stmt = null;
        
         try{
            String query = "UPDATE acessorio"
                    + "SET nome = ?, valor = ? "
                    + "WHERE id_acessorio = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, a.getNome());
            stmt.setDouble(2, a.getValor());
            stmt.setInt(3, a.getIdAcessorio());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Acessorio cadastrada com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao atualizar Acessorio: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
    
    public void destroy(Acessorio a){
        Connection con = Conexao.getConexao();
        PreparedStatement  stmt = null;
        
         try{
            String query = "DELETE FROM acessorio WHERE id_acessorio = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, a.getIdAcessorio());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Acessorio excluido com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao excluir Acessorio: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
}
