/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea14;
import java.util.Scanner;
/**
 *
 * @author ENV
 */
public class Tarea14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          // Creamos el Scanner para pedir datos por teclado
        Scanner leer = new Scanner(System.in);
        
        System.out.println("--- Calculadora de Promedios ---");
        System.out.print("Ingresa la nota 1: ");
        double n1 = leer.nextDouble();
        
        System.out.print("Ingresa la nota 2: ");
        double n2 = leer.nextDouble();
        
        System.out.print("Ingresa la nota 3: ");
        double n3 = leer.nextDouble();

        // 4. Llamada a la función
        double resultado = calcularPromedio(n1, n2, n3);

        // 5. Mostrar el resultado en pantalla
        System.out.println("El promedio final es: " + resultado);
    }

    // 1. Una función con 2. parámetros de entrada y 3. uso de return
    public static double calcularPromedio(double a, double b, double c) {
        double promedio = (a + b + c) / 3;
        return promedio;
    }
}
         

         
         
                
                
 
        
        


    
    

