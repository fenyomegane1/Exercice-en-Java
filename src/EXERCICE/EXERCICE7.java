package EXERCICE;

public class EXERCICE7 {
    public static void main(String[] args) {
        int t[] = {1, 2, 3, 4, 5, 6, 7, 8, 9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40,99, 100 };
        for (int i = 1; i <= 100; i++) {
            if (t[i] % 3 == 0)
                System.out.println("fizz");
            else if (t[i] % 5 == 0)
                System.out.println("buzz");
            else if (t[i] % 3 == 0 && t[i] % 5 == 0)
                System.out.println("fizzbuzz");
            else
                System.out.println(t[i]);
        }

    }
}