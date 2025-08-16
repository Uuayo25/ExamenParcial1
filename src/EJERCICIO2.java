
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author castillo
 */
public class EJERCICIO2 {
public static void main(String[] args) {
     Scanner lector=new Scanner(System.in);
     double x, y;
     String nom, ed;
        System.out.println("INGRESE UN NUMERO: ");
        x=lector.nextDouble();
        if (x==1){
            System.out.println("INGRESE UN NOMBRE");
            nom=lector.next();
            System.out.println("INGRESE LA EDAD");
            ed=lector.next();
            System.out.println("EL NOMBRE ES: "+nom+" SU EDAD ES: "+ed);
        }else if(x==2){
            System.out.println("INGRESE VALOR DEL PRODUCTO");
            x=lector.nextDouble();
            y=x*0.3;
            System.out.println("EL VALOR ES: "+x+" EL DESCUENTO ES: "+y);
        }else{
            System.out.println("ERROR, INTENTE NUEVAMENTE");
        } 
    }
}