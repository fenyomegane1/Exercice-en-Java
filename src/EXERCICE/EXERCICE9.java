package EXERCICE;

import java.util.Scanner;

public class EXERCICE9 {
    public static boolean estpair(int n) {
        return n % 2 == 0;
    }
    public static void main(String[] args) {
        int nbre ;
        Scanner sc=new Scanner(System.in);
                System.out.println("entrer un nombre");
        nbre= sc.nextInt();
        boolean result= estpair(nbre);
        if (result==true)
            System.out.println("nombre pair");
            else
            System.out.println("nombre est impair");
    }
}
