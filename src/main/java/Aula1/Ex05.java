/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Aula1;

import utils.Entrada;

/**
 *
 * @author LUCAS.BARRONIO
 */
public class Ex05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String produto;
        double preco;

        produto = Entrada.leiaString("Digite o nome do produto.");
        preco = Entrada.leiaDouble("Digite o preço do produto.");

        boolean confirma = Entrada.leiaBoolean("Confirma compra?");

        if (!confirma) {
            System.out.println("Compra cancelada.");
            System.exit(0);
        }

        System.out.println(produto + " de R$" + preco + " comprado com sucesso.");
        System.exit(0);
    }
}
