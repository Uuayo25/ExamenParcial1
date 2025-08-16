
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author castillo
 */
public class EJERCICIO3 {
     public static void main(String[] args) {
         Scanner lector=new Scanner(System.in);
         String con;
         int em1=0, em2=0;
         double s, sue1=0, sue2=0, t;
         do{
         System.out.println("ingrese su sueldo ");
         s=lector.nextDouble(); 
            if(s>=100 & s<=300){
                sue1=sue1+s;
                em1=em1+1;
            }else if(s>300 & s<=500){
                sue2=sue2+s;
                em2=em2+1;
            }else{
                System.out.println("ingrese un sueldo valido ");
            } 
         System.out.println("desea continuar? S=si ");    
         con=lector.next();
         }while(con.equals('S'));
         System.out.println("cantidad de empleados que cobran entra Q.100 y Q.300 "+em1);
         System.out.println("cantidad de empleados que cobran mas de Q.300 "+em2);
         t=sue2+sue1;
         System.out.println("La cantidad que paga la empresa en sueldos es de: "+t);
     }
}