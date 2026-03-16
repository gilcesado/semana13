/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana13;
import java.util.Scanner;
/**
 * @author USUARIO
 */
public class Semana13 {
    Scanner sc = new Scanner(System.in);
    public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }

    public static void main(String[] args) {
        double precio = 10;
        int cantidad = 3;
        double resultado = calcularTotal(precio, cantidad);
        System.out.println("Total: " + resultado );
        // TODO code application logic here
    }
    
}
