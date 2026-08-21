package EXERCICE;

import java.util.Scanner;

public class EXERCICE5 {
    public static void main(String[] args) {
// double nombre;
//    Scanner sc= new Scanner (System.in);
//        System.out.println("entrez un nombre");
//     nombre= sc.nextDouble();
//     if(nombre%2==0)
//         System.out.println("c'est un nombre pair");
//     else
//         System.out.println("c'est un nombre impair");
//
     double note;
        Scanner sc= new Scanner (System.in);
        System.out.println("entrez une note");
        note= sc.nextDouble();
        if (note<0 || note>20)

           System.out.println("note invalide");
        else if (note<10)
            System.out.println("mention insuffisante");
        else if (note>=10 && note<12)
            System.out.println("mention passable");
        else if (note >= 12 && note<14)
            System.out.println("mention bien");
        else
            System.out.println("tres bien");
        }

    }
//        int note;
//        Scanner sc= new Scanner (System.in);
//        System.out.println("entrez une note");
//        note= sc.nextInt();
//    switch (note/2){
//        case  (4): case (2): case (3):case (1):
//            System.out.println("mention insuffisante");
//        break;
//        case (5):
//            System.out.println("mention passable");
//        case  (6):
//            System.out.println("mention bien");
//            break;
//        case  (7): case (8): case (9): case (10):
//            System.out.println("mention tres bien");
//            break;
//        default:
//            System.out.println("note invalide");
//    }
//
//    }


