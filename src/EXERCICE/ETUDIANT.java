package EXERCICE;

public class ETUDIANT {
    String nom;
    int age;

    public ETUDIANT(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    void sepresenter() {
        System.out.println("je suis" + nom);
    }
    public String getNom(){
        return this.nom;
    }
}
