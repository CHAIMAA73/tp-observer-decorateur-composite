package ma.enset.observer;

public class Main {
    public static void main(String[] args) {
        ObservableImpl observable = new ObservableImpl();
        Observer o1 = new ObserverImpl1();
        Observer o2 = new ObserverImpl2();

        observable.subscribe(o1);
        observable.subscribe(o2);

        System.out.println("===== setState(10) =====");
        observable.setState(10);

        System.out.println("\n===== setState(20) =====");
        observable.setState(20);

        System.out.println("\n===== Désabonnement de ObserverImpl1 =====");
        observable.unsubscribe(o1);

        System.out.println("===== setState(60) =====");
        observable.setState(60);
    }
}