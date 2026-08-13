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
public class RemoverProduto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/univates-pa";
        String usuario = "postgres";
        String senha = "postgres";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha)) {
            String delete = "DELETE FROM produtos WHERE id = ?";
            String select = "SELECT * FROM produtos WHERE id = ?";
            PreparedStatement pstmtDelete = conexao.prepareStatement(delete);
            PreparedStatement pstmtSelect = conexao.prepareStatement(select);
            
            int id = Entrada.leiaInt("ID:");
            pstmtDelete.setInt(1, id);
            pstmtSelect.setInt(1, id);

            ResultSet rs = pstmtSelect.executeQuery();
            String produto = "";

            if (!rs.next()) {
                System.out.println("Produto não existe ou não foi encontrado.");
                System.exit(0);
            }

            produto = rs.getString("nome") + " (Cat.: " + rs.getString("categoria") +  " )" + ", R$" + rs.getDouble("preco");
            System.out.println(produto);

            boolean confirma = Entrada.leiaBoolean("Deseja realmente remover " + produto + "?");

            if (!confirma) {
                System.out.println(produto + " não foi removido.");
                System.exit(0);
            }

            int linhas = pstmtDelete.executeUpdate();
            if (linhas == 0) {
                System.out.println(produto + " não pode ser removido.");
                System.exit(0);
            }

            System.out.println(produto + " removido com sucesso.");
            System.exit(0);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
