package ma.enset.decorateur.decorateurs;

import ma.enset.decorateur.composants.Boisson;

public class Noisette extends DecorateurIngredient {
    public Noisette(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + ", Noisette";
    }

    @Override
    public double cout() {
        return boisson.cout() + 5;
    }
}