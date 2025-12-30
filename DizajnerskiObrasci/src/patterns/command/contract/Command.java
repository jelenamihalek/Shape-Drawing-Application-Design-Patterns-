package patterns.command.contract;

public interface Command {
	void execute();
	void unexecute();
}
