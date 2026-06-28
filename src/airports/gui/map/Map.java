package airports.gui.map;

import java.awt.Color;
import java.awt.Graphics;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import airports.data.Airport;

public class Map extends JPanel {
	private MapTab owner;
	
	private double scale;
	private int offsetX;
	private int offsetY;
	private static final int PADDING = 40;
	
	public Map(MapTab owner) {
		this.owner = owner;
	}

	@Override
	protected void paintComponent(Graphics g) {
	    super.paintComponent(g);
	    
	    updateTransform();

	    for (Airport a : owner.airports) {
	        int x = (int)((a.getX() + 180) * scale) + offsetX;
	        int y = (int)((90 - a.getY()) * scale) + offsetY;

	        g.setColor(Color.GRAY);
	        g.fillRect(x - 3, y - 3, 6, 6);

	        g.setColor(Color.BLACK);
	        g.drawString(a.getCode(), x + 5, y - 5);
	    }
	}

	private void updateTransform() {
	    int w = getWidth() - 2 * PADDING;
	    int h = getHeight() - 2 * PADDING;
	    
	    double scaleX = w / 360.0;
	    double scaleY = h / 180.0;

	    scale = Math.min(scaleX, scaleY);
	    
	    offsetX = (int)((getWidth() - 360 * scale) / 2);
	    offsetY = (int)((getHeight() - 180 * scale) / 2);
	}
}
