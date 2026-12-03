package ma.enset.decorateur.composants;

public class Deca extends Boisson {
    public Deca() {
        description = "Déca";
    }

    @Override
    public double cout() {
        return 10;
    }
}