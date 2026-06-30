package airports.gui.map;

import java.awt.Color;
import java.awt.Graphics;

public class SelectedAirport extends Thread {
	private int x, y;
	private Map map;
	private volatile Color color;
	
	public SelectedAirport(int x, int y, Map map) {
		this.x = x;
		this.y = y;
		this.map = map;
	}
	
	@Override
	public void run() {
		try {
			while (!Thread.interrupted()) {
				color = Color.RED;
				map.repaint();
				sleep(300);
				color = Color.GRAY;
				map.repaint();
				sleep(1000);
			}
		} catch (InterruptedException e) {}
		finally {
			color = Color.GRAY;
			map.repaint();
		}
	}
	
	public boolean matches(int x, int y) {
		return this.x == x && this.y == y;
	}
	
	public Color getColor() {
		return color;
	}
}
