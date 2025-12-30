package patterns.strategy;

public class DataSaver {

	private SaveStrategy strategy;

    public void setStrategy(SaveStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean saveData(Object data, String fileName) {
        return strategy.save(data, fileName);
    }
    
}
