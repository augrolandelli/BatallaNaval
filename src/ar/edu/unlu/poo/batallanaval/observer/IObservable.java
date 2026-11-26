package ar.edu.unlu.poo.batallanaval.observer;

import jdk.jfr.Event;

public interface IObservable {
    void addObserver(IObserver o);
    void removeObserver(IObserver o);
    void notifyObservers(Object e);
}
