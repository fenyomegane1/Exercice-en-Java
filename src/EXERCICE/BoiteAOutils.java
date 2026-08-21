package EXERCICE;

import java.util.Scanner;

public class BoiteAOutils {
    public static boolean estpair(int n){
        return n%2==0;
    }
    public static int carre(int n){
        return n*n;
    }
    public static boolean estPalindrome(String mot){
        mot=mot.toLowerCase();
        String motInverse ="";
        for (int i=mot.length()-1;i>=0;i--) {
            motInverse += mot.charAt(i);
        }
        return mot.contentEquals(motInverse);
    }
    public static void main( String[] args){
        double nombre1,nombre2;
        Scanner sc = new Scanner(System.in);
        System.out.println("entrer le premier nombre");
        System.out.println("entrer le deuxieme nombre");
        nombre1= sc.nextDouble();
        nombre2= sc.nextDouble();
        boolean result= estpair(int n);
        if (result==true)
            System.out.println("nombre pair");
        else
            System.out.println("nombre est impair");
        int resultat =carre(int n);
        System.out.println("le carre du nombre est" +resultat);
        String resut=estPalindrome(String mot);
        if ()




    }
    }
}
