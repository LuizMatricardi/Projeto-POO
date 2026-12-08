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
import model.bean.Marca;
/**
 *
 * @author Aluno
 */
public class MarcaDAO {
    public void create(Marca m){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "INSERT INTO marca(nome) VALUES(?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, m.getNome());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null,"Marca Cadastrada com Sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao cadastrar Marca: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Marca> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Marca> listaMarca = new ArrayList();
        
        try{
            String query = "SELECT * FROM marca";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                Marca m = new Marca();
                m.setIdMarca(rs.getInt("id_marca"));
                m.setNome(rs.getString("nome"));
                
                listaMarca.add(m);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao cadastrar Marca: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaMarca;
    }
    
    public Marca read(int id){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try{
            String query = "SELECT * FROM marca WHERE id_marca = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                Marca m = new Marca();
                m.setIdMarca(rs.getInt("id_marca"));
                m.setNome(rs.getString("nome"));
                
                return m;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao buscar Marca: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
        
    }
    
    public void update(Marca m){
        Connection con = Conexao.getConexao();
        PreparedStatement  stmt = null;
        
         try{
            String query = "UPDATE marca SET nome = ? WHERE id_marca = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, m.getNome());
            stmt.setInt(2, m.getIdMarca());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Marca cadastrada com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao atualizar Marca: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
    
    public void destroy(Marca m){
        Connection con = Conexao.getConexao();
        PreparedStatement  stmt = null;
        
         try{
            String query = "DELETE FROM marca WHERE id_marca = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, m.getIdMarca());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Marca excluida com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao excluir Marca: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
}