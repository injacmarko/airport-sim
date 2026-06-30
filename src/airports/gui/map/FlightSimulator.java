package airports.gui.map;

import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

import javax.swing.JLabel;

import airports.data.Airport;
import airports.data.Flight;
import airports.data.Time;

public class FlightSimulator extends Thread {
	private PriorityQueue<Flight> flights;
    private HashMap<Airport, Integer> lastTakeoff = new HashMap<>();
	private Map map;
	private JLabel timeLabel;
	private int simTime = 0;
	private volatile boolean paused = false;
	
	public FlightSimulator(Map map, JLabel timeLabel) {
		this.map = map;
		this.timeLabel = timeLabel;
		
		flights = new PriorityQueue<>((f1, f2) -> Time.compare(f1.getDepartureTime(), f2.getDepartureTime()));
	}
	
	@Override
	public void run() {
		try {
			while (!Thread.interrupted()) {
				timeLabel.setText(new Time(simTime).toString());
				while (!flights.isEmpty()
	                    && flights.peek().getDepartureTime().toMinutes() <= simTime) {
	                Flight f = flights.peek();
	                Airport dep = f.getDeparting();
	                Integer last = lastTakeoff.get(dep);
	
	                if (last == null || simTime - last >= 10) {
	                    flights.poll();
	                    lastTakeoff.put(dep, simTime);
	                    FlightDrawer drawer = new FlightDrawer(f, map, this);
	                    map.addActiveFlight(drawer);
	                    drawer.start();
	                } else {
	                    break;
	                }
	            }
	            sleep(100);
	            simTime++;
	            synchronized (this) {
	            	while (paused) {
	            		wait();
	            	}	            	
	            }
            }
		} catch (InterruptedException e) {}
	}
	
	public void populate(ArrayList<Airport> airports) {
		flights.clear();
		
		for (Airport a : airports) {
			for (Flight f : a.getDepartures()) {
				flights.add(f);
			}
		}
	}
	
	public int getSimTime() {
		return simTime;
	}
	
	public boolean isPaused() {
		return paused;
	}
	
	public synchronized void pause() {
		paused = true;
	}
	
	public synchronized void unpause() {
		paused = false;
		notify();
	}
}
