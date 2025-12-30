package patterns.strategy;

public interface SaveStrategy {

	boolean save(Object data, String fileName);
}
