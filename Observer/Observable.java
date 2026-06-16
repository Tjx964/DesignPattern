package Observer;

import java.util.ArrayList;
import java.util.List;

public abstract class Observable {
    private List<Observer> observers = new ArrayList<>();
    private boolean changed = false;

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void deleteObserver(Observer o) {
        observers.remove(o);
    }

    public void setChange() {
        this.changed = true;
    }

    public void notifyObservers(Object arg) {
        if (changed) {
            for (Observer o : observers) {
                o.update(this, arg);
            }
            changed = false;
        }
    }
}
