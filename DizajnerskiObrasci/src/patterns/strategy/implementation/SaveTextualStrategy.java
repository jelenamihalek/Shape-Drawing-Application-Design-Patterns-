package patterns.strategy.implementation;

import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JOptionPane;

import patterns.strategy.SaveStrategy;

public class SaveTextualStrategy implements SaveStrategy {

	@Override
	public boolean save(Object data, String fileName) {
		try {
		    FileWriter w=new FileWriter(fileName);
		    w.write((String)data);
		    w.close();
		    return true;
		} catch (IOException e) {
	    	JOptionPane.showMessageDialog(null, "Save failed");
	        e.printStackTrace();
	        return false;
	    }
	}

}
