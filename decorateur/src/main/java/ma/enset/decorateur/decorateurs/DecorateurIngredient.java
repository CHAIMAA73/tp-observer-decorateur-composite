package ma.enset.decorateur.decorateurs;

import ma.enset.decorateur.composants.Boisson;

public abstract class DecorateurIngredient extends Boisson {
    protected Boisson boisson;

    public DecorateurIngredient(Boisson boisson) {
        this.boisson = boisson;
    }

    @Override
    public abstract String getDescription();
}