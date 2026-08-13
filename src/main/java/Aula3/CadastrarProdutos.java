/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Aula3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import utils.Entrada;

/**
 *
 * @author LUCAS.BARRONIO
 */
public class CadastrarProdutos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/univates-pa";
        String usuario = "postgres";
        String senha = "postgres";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha)) {
            String insert = "INSERT INTO produtos (nome, preco, categoria) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conexao.prepareStatement(insert);

            for (int i = 0; i < 3; i++) {
                String nome = Entrada.leiaString("Nome do produto");
                double preco = Entrada.leiaDouble("Preço do produto");
                String categoria = Entrada.leiaString("Categoria do produto");            

                pstmt.setString(1, nome);
                pstmt.setDouble(2, preco);
                pstmt.setString(3, categoria);

                pstmt.executeUpdate();

                System.out.println("Produto " + nome + " (" + categoria + ")" + " cadastrado. \nPreço: R$" + preco);
            }

            System.exit(0);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
