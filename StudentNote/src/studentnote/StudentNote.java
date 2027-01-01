/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentnote;
import java.util.Scanner;
/**
 *
 * @author fresnel
 */
public class StudentNote {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
               Scanner scanner = new Scanner(System.in);

               System.out.print("Entrez le nom de l'élève : ");

               String nom = scanner.nextLine();

              System.out.println("Nom de l'élève : " + nom);   
    }
}