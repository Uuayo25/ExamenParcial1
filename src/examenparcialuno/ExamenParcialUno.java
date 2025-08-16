/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenparcialuno;

import java.util.Scanner;

/**
 *
 * @author castillo
 */
public class ExamenParcialUno {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector = new Scanner(System.in);
        double notas;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese las notas " + i + ": ");
            notas = lector.nextDouble();
            if (notas > 7) {
                System.out.println("PROMOCIONADO");
            } else if (notas >= 4 && notas <= 7) {
                System.out.println("REGULAR");
            } else {
                System.out.println("REPROBADO");
            }
        }
    }
}
