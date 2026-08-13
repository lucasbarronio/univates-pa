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
public class Ex03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double nota1;
        double nota2;

        nota1 = Entrada.leiaDouble("Digite a primeira nota.");
        nota2 = Entrada.leiaDouble("Digite a segunda nota.");

        double media = ((nota1 + nota2) / 2);

        if (media >= 7) {
            System.out.println("Voce foi APROVADO com nota " + media + ". Parabéns.");
        } else {
            System.out.println("Voce foi REPROVADO com nota " + media + ". Tente novamente.");
        }
        System.exit(0);
    }
}
