package EXERCICE;

import java.util.Scanner;

public class EXERCICE6 {
    public static void main(String[] args){
         double nombre;
         Scanner sc = new Scanner(System.in) ;
         System.out.println("entrer un nombre entre 1 et10");
         nombre= sc.nextDouble();
          if (nombre<1 || nombre>10) {
              System.out.println("ERREUR! LE NOMBRE DOIT ETRE ENTRE 1 ET 10");
          }
          else{
           for ( int i =0 ; i<=10 ; i++){

               System.out.println(nombre+ "* " +i +"="+nombre*i);
           }
    }
    }
}
