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
public class Ex06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int qtdNumeros;

        qtdNumeros = Entrada.leiaInt("Quantos números deseja informar?");

        int resultado = 0;
        for (int i = 0; i < qtdNumeros; i++) {
            resultado += Entrada.leiaInt("Digite o " + (i + 1) + "º número.");
        }

        System.out.println("Resultado: " + resultado);
        System.exit(0);
    }
}
