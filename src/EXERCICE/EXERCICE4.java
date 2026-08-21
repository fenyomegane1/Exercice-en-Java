package EXERCICE;

import java.util.Scanner;

public class EXERCICE4 {
    public static void main(String[] args) {
            String prenom;
            int age,anneeN;
            final int anneA=2026;
            Scanner sc= new  Scanner(System.in);
            System.out.println("entrez votre prenom");
            prenom=sc.nextLine();
            System.out.println("entrez votre annee de naissance");
            anneeN=sc.nextInt();
             age=anneA-anneeN;
            System.out.println("le prenom " +prenom );
            System.out.println("l'age " +age );
        }
}
