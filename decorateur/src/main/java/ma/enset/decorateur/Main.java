package ma.enset.decorateur;

import ma.enset.decorateur.composants.Boisson;
import ma.enset.decorateur.composants.Deca;
import ma.enset.decorateur.composants.Espresso;
import ma.enset.decorateur.composants.Sumatra;
import ma.enset.decorateur.decorateurs.Caramel;
import ma.enset.decorateur.decorateurs.Chocolat;
import ma.enset.decorateur.decorateurs.Noisette;

public class Main {
    public static void main(String[] args) {
        // 1. Boisson simple, sans supplément
        Boisson b1 = new Espresso();
        afficher(b1);

        // 2. Déca avec Caramel
        Boisson b2 = new Deca();
        b2 = new Caramel(b2);
        afficher(b2);

        // 3. Sumatra avec double Chocolat et Noisette
        Boisson b3 = new Sumatra();
        b3 = new Chocolat(b3);
        b3 = new Chocolat(b3);
        b3 = new Noisette(b3);
        afficher(b3);

        // 4. Écriture imbriquée en une seule ligne
        Boisson b4 = new Noisette(new Caramel(new Chocolat(new Espresso())));
        afficher(b4);
    }

    private static void afficher(Boisson boisson) {
        System.out.println(boisson.getDescription() + " : " + boisson.cout() + " DH");
    }
}