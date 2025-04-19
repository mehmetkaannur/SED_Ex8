package Q2;

import javax.smartcardio.Card;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class CardChecker {

    private final int validLength = 12;
    private final List<Observer> observers = new ArrayList<>();

    public boolean validate(String number) {
        return number.length() == validLength;

    }

    public int getObserverCount() {
        return observers.size();
    }

    public void addObservers(Observer observer) {
        observers.add(observer);
    }

    public void removeObservers(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        observers.forEach(Observer::update);
    }

    public static class CardObserver implements Observer {

        @Override
        public void update() {
            // do nothing
        }
    }
}
