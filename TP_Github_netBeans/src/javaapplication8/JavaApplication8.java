/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication8;
import java.util.Scanner;
/**
 *
 * @author mayma
 */
public class JavaApplication8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez le prénom :");
        String prenom = scanner.nextLine();
        System.out.print("Entrez un nombre");
        int a = scanner.nextInt();
        System.out.print("Entrez un deuxieme nombre");
        int b = scanner.nextInt();
        int somme = a + b;
        System.out.println("Bonjour " + prenom + ", la somme est : " + somme);
        scanner.close();
    }
    
}
