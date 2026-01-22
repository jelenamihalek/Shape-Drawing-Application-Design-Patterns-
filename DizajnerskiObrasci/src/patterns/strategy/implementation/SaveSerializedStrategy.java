package patterns.strategy.implementation;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import javax.swing.JOptionPane;
import patterns.strategy.SaveStrategy;

public class SaveSerializedStrategy implements SaveStrategy {

	@Override
	public boolean save(Object data, String fileName) {
		try {
			 FileOutputStream foutS = new FileOutputStream(fileName);
			 ObjectOutputStream outS = new ObjectOutputStream(foutS);
			 outS.writeObject(data);
			 JOptionPane.showMessageDialog(null, "Save successful");
			 outS.close();
			 foutS.close();
			 return true;
	    } catch (IOException e) {
	    	JOptionPane.showMessageDialog(null, "Save failed");
	    	e.printStackTrace();
	    	return false;
	    } 
	}

}
