package ma.enset.decorateur.decorateurs;

import ma.enset.decorateur.composants.Boisson;

public class Chocolat extends DecorateurIngredient {
    public Chocolat(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + ", Chocolat";
    }

    @Override
    public double cout() {
        return boisson.cout() + 4;
    }
}