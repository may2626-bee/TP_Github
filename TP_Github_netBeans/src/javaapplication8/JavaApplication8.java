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
        
        System.out.println("Choisis une operation a faire :");
        System.out.println("1 - Somme");
        System.out.println("2 - Difference");
        System.out.println("3 - Produit");
        System.out.println("4- Moyenne");
        System.out.println("Ton choix :");
        int choix = scanner.nextInt();
        
        if (choix==1) {
            int somme = a + b;
            System.out.println("Bonjour " + prenom + ", la somme est : " + somme);
        } else if (choix==2) {
            int difference = a - b;
            System.out.println("Bonjour " + prenom + ", la difference est : " + difference);    
        } else if (choix==3) {
            int produit = a * b;
            System.out.println("Bonjour " + prenom + ", le produit est : " + produit);
        } else if (choix==4) {
            double moyenne = (a + b) / 2.0;
            System.out.println("Bonjour " + prenom + ", la moyenne est : " + moyenne);
        } else {
            System.out.println("Choix impossible.");
        }
             
        scanner.close();
    }
    
}
