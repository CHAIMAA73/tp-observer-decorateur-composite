package ma.enset.observer;

public class ObserverImpl1 implements Observer {
    @Override
    public void update(Observable observable) {
        if (observable instanceof ObservableImpl obs) {
            System.out.println("********* ObserverImpl1 *********");
            System.out.println("Nouvel état : " + obs.getState());
            System.out.println("*********************************");
        }
    }
}