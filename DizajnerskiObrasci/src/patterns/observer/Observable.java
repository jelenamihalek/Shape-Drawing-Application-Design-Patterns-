package patterns.observer;


public interface Observable {
	void registerObserver(Observer observer);
	void notifyObserver();
}
