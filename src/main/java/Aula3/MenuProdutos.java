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
public class MenuProdutos {

    static String url = "jdbc:postgresql://localhost:5432/univates-pa";
    static String usuario = "postgres";
    static String senha = "postgres";

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);) {
            int opcao = 0;
            do {
                opcao = Entrada.leiaInt("Opção:");
                switch (opcao) {
                    case 1: cadastrar(); break;
                    case 2: listar(); break;
                    case 3: atualizar(); break;
                    case 4: remover(); break;
                }
            } while (opcao != 5);

            System.exit(0);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void cadastrar() {
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);) {
            String insert = "INSERT INTO produtos (nome, preco, categoria) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conexao.prepareStatement(insert);

            String nome = Entrada.leiaString("Nome do produto");
            double preco = Entrada.leiaDouble("Preço do produto");
            String categoria = Entrada.leiaString("Categoria do produto");            

            pstmt.setString(1, nome);
            pstmt.setDouble(2, preco);
            pstmt.setString(3, categoria);

            pstmt.executeUpdate();

            System.out.println("Produto " + nome + " (" + categoria + ")" + " cadastrado. \nPreço: R$" + preco);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void listar() {
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);) {
            String select = "SELECT * FROM produtos WHERE nome ILIKE ?";
            PreparedStatement pstmt = conexao.prepareStatement(select);

            String termo = Entrada.leiaString("Buscar:");       
            pstmt.setString(1, "%" + termo + "%");

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getRow() + " - " +  rs.getString("nome") + ", R$" + rs.getDouble("preco"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void atualizar() {
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);) {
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
            }

            System.out.println("Produto editado com sucesso.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void remover() {
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);) {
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
            }

            produto = rs.getString("nome") + " (Cat.: " + rs.getString("categoria") +  " )" + ", R$" + rs.getDouble("preco");
            System.out.println(produto);

            boolean confirma = Entrada.leiaBoolean("Deseja realmente remover " + produto + "?");

            if (!confirma) {
                System.out.println(produto + " não foi removido.");
            }

            int linhas = pstmtDelete.executeUpdate();
            if (linhas == 0) {
                System.out.println(produto + " não pode ser removido.");
            }

            System.out.println(produto + " removido com sucesso.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
