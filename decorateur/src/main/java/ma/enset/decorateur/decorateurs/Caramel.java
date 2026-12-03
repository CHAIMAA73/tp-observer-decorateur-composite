package ma.enset.decorateur.decorateurs;

import ma.enset.decorateur.composants.Boisson;

public class Caramel extends DecorateurIngredient {
    public Caramel(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + ", Caramel";
    }

    @Override
    public double cout() {
        return boisson.cout() + 3;
    }
}