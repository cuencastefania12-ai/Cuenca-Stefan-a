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
public class ejercicio6 {
 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Crear variable para almacenar el gusto de helado
        System.out.print("Ingresa el gusto de helado: ");
        String gusto = scanner.nextLine();

        // Estructura condicional
        if (gusto.equalsIgnoreCase("chocolate") ||
            gusto.equalsIgnoreCase("vainilla") ||
            gusto.equalsIgnoreCase("frutilla") ||
            gusto.equalsIgnoreCase("dulce de leche")) {
            
            System.out.println("Sí, hay " + gusto);
        } else {
            System.out.println("No hay " + gusto);
        }

        scanner.close();
    }
}

