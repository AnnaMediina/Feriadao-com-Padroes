/*A classe subject implementa o padrão observador, adiciona, remove e notifica os observadores existentes. */

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Subject{
    private List<Observer> observadores = new ArrayList<Observer>();

    public void addObserver(Observer observer){
        observadores.add(observer);
    }

    public void removeObserver(Observer observer){
        observadores.remove(observer);
    }

    public void notificarObservadores(Livro livro, String acao){
    Iterator it = observadores.iterator();
    while (it.hasNext()) {
      Observer obs= (Observer) it.next();
      obs.update(livro, acao); 
    }
  }
}

interface Observer{
    public void update(Livro livro, String acao);
}