/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Estudiante
 */
public class ejecicio4 {
    public static void main(String[] args) {
       
     Scanner teclado = new Scanner(System.in);
    
        System.out.println("ingresar el nombre de la receta:");
        String nombre= teclado.nextLine();
        System.out.println("el nombre de tu receta es:"+ nombre);
        
        System.out.println("ingresar los ingredientes principales:");
        String ingredientes= teclado.nextLine();
        System.out.println("los ingredientes principales son:");
        
        System.out.println("ingresar el tiempo de preparacion:");
        String minutos= teclado.nextLine();
        System.out.println("el tiempo de preparacion es:");
        
        System.out.println(" que dificultades tuviste baja,media,alta:");
        System.out.println("ingresr las dificultades:");
        String dificultad = teclado.nextLine();

        

    }
    
}
