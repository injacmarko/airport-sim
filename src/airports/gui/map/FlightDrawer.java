package airports.gui.map;

import airports.data.Airport;
import airports.data.Flight;

public class FlightDrawer extends Thread {
	private Flight f;
	private Map map;
	private FlightSimulator flightSim;
	private volatile double lon, lat;
	private volatile boolean paused = false;
	
	public FlightDrawer(Flight f, Map map, FlightSimulator flightSim) {
		this.f = f;
		this.map = map;
		this.flightSim = flightSim;
		
		lon = f.getDeparting().getX();
		lat = f.getDeparting().getY();
	}
	
	@Override
	public void run() {
		try {
            int duration = f.getDuration();
            Airport from = f.getDeparting(), to = f.getArriving();

            int elapsed;
            while ((elapsed = flightSim.getSimTime() - f.getDepartureTime().toMinutes()) < duration 
            		&& !Thread.interrupted()) {
                double t = (double) elapsed / duration;
                lon = from.getX() + t * (to.getX() - from.getX());
                lat = from.getY() + t * (to.getY() - from.getY());
                map.repaint();

                sleep(200);
                synchronized (this) {
                	while (paused) {
                		wait();
                	}
                }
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
    
    public synchronized void pause() {
    	paused = true;
    }
    
    public synchronized void unpause() {
    	paused = false;
    	notify();
    }
}
