package Behavioral.Observer.subject;

import Behavioral.Observer.display.Observer;

public interface Subject {

    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}
