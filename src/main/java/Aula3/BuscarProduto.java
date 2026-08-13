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
public class BuscarProduto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/univates-pa";
        String usuario = "postgres";
        String senha = "postgres";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha)) {
            String select = "SELECT * FROM produtos WHERE nome ILIKE ?";
            PreparedStatement pstmt = conexao.prepareStatement(select);
            
            String termo = Entrada.leiaString("Buscar:");       
            pstmt.setString(1, "%" + termo + "%");

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getRow() + " - " +  rs.getString("nome") + ", R$" + rs.getDouble("preco"));
            }

            System.exit(0);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
