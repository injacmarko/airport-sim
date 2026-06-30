package airports.gui.map;

import java.awt.Graphics;

import airports.data.Airport;
import airports.data.Flight;

public class FlightDrawer extends Thread {
	private Flight f;
	private Map map;
	private int startMinute;
	private volatile double lon, lat;
	
	public FlightDrawer(Flight f, Map map, int startMinute) {
		this.f = f;
		this.map = map;
		this.startMinute = startMinute;
		
		lon = f.getDeparting().getX();
		lat = f.getDeparting().getY();
	}
	
	@Override
	public void run() {
		try {
			int elapsed = 0;
            int duration = f.getDuration();
            Airport from = f.getDeparting(), to = f.getArriving();

            while (elapsed < duration) {
                double t = (double) elapsed / duration;
                lon = from.getX() + t * (to.getX() - from.getX());
                lat = from.getY() + t * (to.getY() - from.getY());
                map.repaint();

                sleep(200);
                elapsed += 2;
            }
            lon = to.getX();
            lat = to.getY();
		} catch (InterruptedException e) {}
		finally {
            map.removeActiveFlight(this);
            map.repaint();
        }
	}
	
	public int getScreenX() {
		return map.mapX((int) Math.round(lon));
	}
	
    public int getScreenY() {
    	return map.mapY((int) Math.round(lat));
    }
}
