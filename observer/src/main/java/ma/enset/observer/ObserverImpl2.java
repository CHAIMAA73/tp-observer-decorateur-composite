package ma.enset.observer;

import java.util.ArrayList;
import java.util.List;

public class ObserverImpl2 implements Observer {
    private List<Integer> history = new ArrayList<>();

    @Override
    public void update(Observable observable) {
        if (observable instanceof ObservableImpl obs) {
            history.add(obs.getState());
            double somme = 0;
            for (int valeur : history) {
                somme += valeur;
            }
            System.out.println("$$$$$$$$$ ObserverImpl2 $$$$$$$$$");
            System.out.println("Historique : " + history);
            System.out.println("Moyenne = " + somme / history.size());
            System.out.println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
        }
    }
}