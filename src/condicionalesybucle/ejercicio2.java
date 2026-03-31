/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package condicionalesybucle;

import java.util.Scanner;
  
/**
 *
 * @author Estudiante
 */
public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("ingresar un numero para saber su valor");
        int num=sc.nextInt();
        
        if (num>0){
            System.out.println("numero positivo:");
            
        }else if(num<0){
            System.out.println("numero negativo:");            
        }else{
            System.out.println("numero neutro:");
        }   
    } 
 
}
