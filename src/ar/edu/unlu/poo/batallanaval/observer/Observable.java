package ar.edu.unlu.poo.batallanaval.observer;

import ar.edu.unlu.poo.batallanaval.model.Evento;

import java.util.ArrayList;
import java.util.List;

public abstract class Observable implements IObservable{
    List<IObserver> observers;

    public Observable(){
        observers = new ArrayList<>();
    }

    public void addObserver(IObserver o){
        if(!observers.contains(o)){
            observers.add(o);
        }else{
            throw new IllegalArgumentException("Observer ya en la lista");
        }
    }
    public void removeObserver(IObserver o){
        if(observers.contains(o)){
            observers.remove(o);
        }else{
            throw new IllegalArgumentException("Observer no esta en la lista");
        }
    }

    public void notifyObservers(Object e){
        for(IObserver io : observers){
            io.update(e);
        }
    }

}
