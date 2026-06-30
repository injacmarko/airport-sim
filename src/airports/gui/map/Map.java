package airports.gui.map;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import airports.data.Airport;
import airports.gui.WindowTimer;

public class Map extends JPanel {
	private HashMap<Airport, Boolean> airports = new HashMap<>();
	private SelectedAirport selected;
	private WindowTimer timer;
	
	private double scale;
	private int offsetX;
	private int offsetY;
	private static final double ZOOM = 2.;
	static final int BASE_WIDTH = 1440;
	static final int BASE_HEIGHT = 720;
	
	private final List<FlightDrawer> activeFlights = new CopyOnWriteArrayList<>();
	
	public Map(HashMap<Airport, Boolean> airports, WindowTimer timer) {
		this.airports = airports;
		this.timer = timer;
	    
	    updateTransform();
		
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				trySelect(e.getX(), e.getY());
			}
		});
	}

	@Override
	protected void paintComponent(Graphics g) {
	    super.paintComponent(g);

	    for (Entry<Airport, Boolean> entry : airports.entrySet()) {
	    	if (!entry.getValue()) continue;
	  
	        int x = mapX(entry.getKey().getX());
	        int y = mapY(entry.getKey().getY());

	        if (selected != null && selected.matches(entry.getKey().getX(), entry.getKey().getY()))
	        	g.setColor(selected.getColor());	
	        else g.setColor(Color.GRAY);
	        g.fillRect(x - 3, y - 3, 6, 6);

	        g.setColor(Color.BLACK);
	        g.drawString(entry.getKey().getCode(), x + 5, y - 5);
	        
	        g.setColor(Color.BLUE);
	        for (FlightDrawer d : activeFlights) {
	            g.fillOval(d.getScreenX() - 5, d.getScreenY() - 5, 10, 10);
	        }
	    }
	}
	
	public void pauseFlights() {
		for (FlightDrawer fd : activeFlights) {
			fd.pause();
		}
	}
	
	public void unpauseFlights() {
		for (FlightDrawer fd : activeFlights) {
			fd.unpause();
		}
	}

	public void clearActiveFlights() {
		activeFlights.clear();
	}

	public void addActiveFlight(FlightDrawer d) {
		activeFlights.add(d);
	}
	
	public void removeActiveFlight(FlightDrawer d) {
		activeFlights.remove(d);
	}
	
	public int mapX(int x) {
		return (int)((x + 180) * scale) + offsetX;
	}
	
	public int mapY(int y) {
		return (int)((90 - y) * scale) + offsetY;
	}

	private void updateTransform() {
	    int w = (int) ZOOM * BASE_WIDTH;
	    int h = (int) ZOOM * BASE_HEIGHT;
	    
	    setPreferredSize(new Dimension(w, h));
	    
	    double scaleX = w / 360.0;
	    double scaleY = h / 180.0;

	    scale = Math.min(scaleX, scaleY);
	    
	    offsetX = (int)((w - 360 * scale) / 2);
	    offsetY = (int)((h - 180 * scale) / 2);
	}
	
	private void trySelect(int x, int y) {
        final int R = 10;
        
        for (Entry<Airport, Boolean> entry : airports.entrySet()) {
        	if (!entry.getValue()) continue;
	        int ax = mapX(entry.getKey().getX());
	        int ay = mapY(entry.getKey().getY());
	        
	        int dx = x - ax;
	        int dy = y - ay;

	        if (dx * dx + dy * dy <= R * R) {
	        	if (selected != null && selected.matches(ax, ay)) {
	        		selected.interrupt();
	        		selected = null;
	        		timer.unpause();
	        	} else if (selected == null) {
		            selected = new SelectedAirport(entry.getKey().getX(), entry.getKey().getY(), this);
		            selected.start();
		            timer.pause();
	            }
	            break;
	        }
        }
	}
}
