/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagnostico;
import java.util.Scanner;
/**
 *
 * @author Estudiante
 */
public class Salario {
    public static void main(String[] args) {
      Scanner teclado=new Scanner(System.in);
        System.out.println("ingresa nombre: ");
        String nombre=teclado.nextLine();
        System.out.println("ingrese la edad:"); 
        int edad=teclado.nextInt();
        System.out.println("ingrese el salario:");
        double salario=teclado.nextDouble();
        System.out.println("ingresa tu nombre"+nombre);
        System.out.println("ingresa tu edad"+ edad);
        System.out.println("ingresa tu salario"+salario);
        
              }
}
