/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package moyenne_;

import java.util.Scanner;

/**
 *
 * @author abuca
 */
public class Moyenne_ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Note1 : ");
        double note1 = sc.nextDouble();
        
        System.out.println("Note2 : ");
        double note2 = sc.nextDouble();
        
        double moyenne = (note1 + note2) / 2 ;
        System.out.println("Moyenne : " + moyenne);
        
        if(moyenne >= 10) {
            System.out.println("Résultat : validé");
        }else {
            System.out.println("Résultat : a revoir");
        }
        
        sc.close();
    }
    
}
