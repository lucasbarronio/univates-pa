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
public class Ex02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String usuario;
        int idade;

        usuario = Entrada.leiaString("Digite o seu nome.");
        idade = Entrada.leiaInt("Digite a sua idade.");

        System.out.println("Olá, " + usuario + ". Ano que vem você terá " + (idade + 1) + " anos, parabéns.");
        System.exit(0);
    }
}
