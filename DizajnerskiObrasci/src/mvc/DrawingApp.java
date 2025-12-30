package mvc;

import java.awt.EventQueue;


public class DrawingApp {

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MvcFrame frame = new MvcFrame();
					MvcController c = new MvcController();
					MvcModel model = new MvcModel();
					c.setFrame(frame);
					c.setModel(model);
					frame.setController(c);
					frame.getView().setModel(model);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

}
