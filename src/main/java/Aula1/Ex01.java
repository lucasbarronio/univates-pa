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
public class Ex01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int num1;
        int num2;

        num1 = Entrada.leiaInt("Digite o primeiro número");
        num2 = Entrada.leiaInt("Digite o segundo número");

        int resultado = num1 + num2;
        System.out.println(resultado);
        System.exit(0);
    }
}
