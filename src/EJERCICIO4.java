
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author castillo
 */
public class EJERCICIO4 {
    public static void main(String[] args) {
        Scanner lector=new Scanner(System.in);
        double pre, des, tot;
        System.out.println("ingrese el costo de los medicamentos");
        pre=lector.nextDouble();
        des=pre*0.1;
        tot=pre-des;
        System.out.println("el descuento es de "+des);
        System.out.println("el precio final es de "+tot);
    }
}
