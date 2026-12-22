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
        
        System.out.print("combien de notes voulez-vous saisir ?");
        int nbNotes = sc.nextInt();

        double somme = 0 ;

        for (int i = 1 ; i<=nbNotes;i++){
            System.out.print("Note" + i + " : ");
            double note = sc.nextDouble();
            somme += note ;
        }
        if (nbNotes > 0 ){
        double moyenne = somme / nbNotes ;
        System.out.println("Moyenne : " + moyenne);
        
        if(moyenne >= 10) {
            System.out.println("Résultat : validé");
        }else {
            System.out.println("Résultat : a revoir");
        }
        
        sc.close();
    }
    
}
}
