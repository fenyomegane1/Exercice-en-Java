package EXERCICE;

public class EXERCICE8 {
    public static void main(String[] args){
        double moyenne , somme;
        double[] notes= {5.0,6.9,7,8.8,11.0,12,13,17};

        somme=0;
        for(double note:notes){
           somme=somme+note ;
        }
        System.out.println("la somme des notes est" +somme);
        moyenne=somme/8;
        System.out.println("la moyenne est" +moyenne);
        double max =notes[0]; double min=notes[0];
        for(double note:notes){
            if(note>max)
                max=note;
            if (note<min)
                min=note;

        }
        System.out.println("la note la plus eleve est"+max);
        System.out.println("la note la plus basse est"+min);
        int compteur=0;
        for(double note:notes){
        if ( note >= 10)
            compteur=compteur+1;
        }
        System.out.println("le nombre d'eleve est"+compteur);
    }
}
