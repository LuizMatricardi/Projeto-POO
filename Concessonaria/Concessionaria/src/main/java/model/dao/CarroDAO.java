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
import model.bean.Carro;
import model.bean.Marca;


/**
 *
 * @author Aluno
 */
public class CarroDAO {
        public void create(Carro c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "INSERT INTO carro(ano, valor, modelo, id_marca) VALUES(?, ?, ?, ?)";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, c.getAno());
            stmt.setDouble(2, c.getValor());
            stmt.setString(3, c.getModelo());
            stmt.setInt(4, c.getMarca().getIdMarca()); //Associaçao com a classe Genero
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null,"Carro Cadastrada com Sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao cadastrar Carca: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Carro> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Carro> listaCarro = new ArrayList();
        
        try{
            String query = "SELECT * FROM Carro";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                Carro c = new Carro();
                c.setId_carro(rs.getInt("id_carro"));
                c.setAno(rs.getInt("ano"));
                c.setValor(rs.getDouble("valor"));
                c.setModelo(rs.getString("modelo"));
                
                //Definir o atributo da associacao(fk)
                MarcaDAO daoMarca = new MarcaDAO();
                Marca m = daoMarca.read(rs.getInt("id_marca"));
                c.setMarca(m);
                        
                listaCarro.add(c);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao cadastrar Carro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaCarro;
    }
    
    public Carro read(int id){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try{
            String query = "SELECT * FROM carro WHERE id _carro = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                Carro c = new Carro();
                c.setId_carro(rs.getInt("id_carro"));
                c.setAno(rs.getInt("ano"));
                c.setValor(rs.getDouble("valor"));
                c.setModelo(rs.getString("modelo"));
                
                return c;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao buscar Carro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
        
    }
    public void update(Carro c) throws SQLException {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE carro " 
                    + "SET anoCarro = ?, valorCarro = ?, modelo = ? "
                    + " WHERE id _carro = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, c.getAno());
            stmt.setDouble(2, c.getValor());
            stmt.setString(3, c.getModelo());
            stmt.setInt(4, c.getId_carro());
            
            stmt.executeUpdate();
        
        JOptionPane.showMessageDialog(null,"Carro Atualizado com Sucesso");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,"Falha ao atualizar Carro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
    }
}
 
    
 

    public void destroy(Carro meuCarro) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
 
