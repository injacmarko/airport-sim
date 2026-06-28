package airports.gui.map;

import java.awt.Color;
import java.awt.Graphics;

public class SelectedAirport extends Thread {
	private int x, y;
	private Graphics g;
	
	public SelectedAirport(int x, int y, Graphics g) {
		this.x = x;
		this.y = y;
		this.g = g;
	}
	
	@Override
	public void run() {
		try {
			while (!Thread.interrupted()) {
				paint(Color.RED);
				sleep(300);
				paint(Color.GRAY);
				sleep(1000);
			}
		} catch (InterruptedException e) {}
		finally {
			paint(Color.GRAY);
		}
	}
	
	public boolean matches(int x, int y) {
		return this.x == x && this.y == y;
	}
	
	private void paint(Color c) {
		g.setColor(c);
        g.fillRect(x - 3, y - 3, 6, 6);
	}
}
