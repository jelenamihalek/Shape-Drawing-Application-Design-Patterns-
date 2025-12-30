package patterns.observer;

import java.util.ArrayList;

public interface Observable {

	void registerObserver(Observer observer);
	void notifyObserver();
	
}
