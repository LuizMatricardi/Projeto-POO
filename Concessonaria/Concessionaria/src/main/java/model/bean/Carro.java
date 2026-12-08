/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;

import java.util.Objects;

/**
 *
 * @author Aluno
 */
public class Carro {
    private int id_carro;
    private int ano;
    private double valor;
    private String modelo;
    private Marca marca; //Associaçao com a classe Marca
    
    public int getId_carro() {
        return id_carro;
    }

    public void setId_carro(int id_carro) {
        this.id_carro = id_carro;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    //Get e set do atributo da associaçao

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }
    
    /* Os dois próximos métodos abaixo servem para poder comparar o Gênero do 
       meuFilme (na TelaFilme com os objetos de Gênero do combobox de Gênero */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Carro carro = (Carro) obj;
        return this.id_carro == carro.id_carro; // visto que id é um identificador único para o Genero
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_carro); // Utiliza o mesmo campo de comparação
    }
}

