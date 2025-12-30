package patterns.observer;

import java.util.ArrayList;

public interface Observer {
	void update(ArrayList<Boolean> changes);
}
