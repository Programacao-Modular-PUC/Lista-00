/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lista.pkg00;

import java.util.Scanner;

/**
 *
 * @author 1593655
 */
public class Lista00 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     // Questão 1
     
     Scanner entrada = new Scanner(System.in);
     
     int n; 
     int resultado = 1;
     
     System.out.println("Digite um numero para o calcular o fatorial: ");
     n = entrada.nextInt();
     
     for(int i = 1; i <= n; i++){
         resultado *= i;
     }
     
     System.out.println("Resultado = " + resultado);
    }
    
}
