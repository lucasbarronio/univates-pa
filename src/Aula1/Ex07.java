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
public class Ex07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int saque;
        int restante;
        boolean continua;

        do {
            int qtdCedulas = 0;
            saque = Entrada.leiaInt("Qual valor deseja sacar?");
            qtdCedulas += saque / 100;
            restante = saque % 100;
            qtdCedulas += restante / 50;
            restante = restante % 50;
            qtdCedulas += restante / 20;
            restante = restante % 20;
            qtdCedulas += restante / 10;
            restante = restante % 10;
            qtdCedulas += restante / 5;
            restante = restante % 5;
            qtdCedulas += restante / 2;
            restante = restante % 2;
            qtdCedulas += restante / 1;

            System.out.println("R$" + saque + " pode ser sacado com no minimo " + qtdCedulas + " de cedula(s).");

            continua = Entrada.leiaBoolean("Deseja continuar?");
        } while (continua);
        System.exit(0);
    }
}
