/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Aula3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import utils.Entrada;

/**
 *
 * @author LUCAS.BARRONIO
 */
public class AtualizarProduto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/univates-pa";
        String usuario = "postgres";
        String senha = "postgres";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha)) {
            String update = "UPDATE produtos SET preco = ?, em_estoque = ?, categoria = ? WHERE id = ?";
            PreparedStatement pstmt = conexao.prepareStatement(update);
            
            int id = Entrada.leiaInt("ID:");
            double novoPreco = Entrada.leiaDouble("Novo preço:");
            boolean novoEstoque = Entrada.leiaBoolean("Em estoque?");
            String novaCategoria = Entrada.leiaString("Nova categoria:");
            pstmt.setDouble(1, novoPreco);
            pstmt.setBoolean(2, novoEstoque);
            pstmt.setString(3, novaCategoria);
            pstmt.setInt(4, id);

            int linhas = pstmt.executeUpdate();

            if (linhas == 0) {
                System.out.println("Produto não pode ser editado.");
                System.exit(0);
            }

            System.out.println("Produto editado com sucesso.");
            System.exit(0);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
