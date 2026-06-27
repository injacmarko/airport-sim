package airports.data;

import java.util.ArrayList;

public class Airport {
	private String name;
	private String code;
	private int x;
	private int y;
	private ArrayList<Flight> departures = new ArrayList<>();
	private ArrayList<Flight> arrivals = new ArrayList<>();
	
	public Airport(String ime, String kod, int x, int y) {
		this.name = ime;
		this.code = kod;
		this.x = x;
		this.y = y;
	}
	
	public ArrayList<Flight> getDepartures() {
		return departures;
	}

	public ArrayList<Flight> getArrivals() {
		return arrivals;
	}
	
	public String getCode() {
		return code;
	}
	
	public String getName() {
		return name;
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	
	public void addDeparture(Flight dep) {
		departures.add(dep);
	}
	
	public void addArrival(Flight arr) {
		arrivals.add(arr);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
		if (obj == this) return true;
		if (!(obj instanceof Airport)) return false;
		Airport a = (Airport)obj;
		return name.equals(a.name) && code.equals(a.code) && (x == a.x && y == a.y);
	}
	
	public boolean overlaps(Airport a) {
		if (a == this) return true;
		return name.equals(a.name) || code.equals(a.code) || (x == a.x && y == a.y);
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(name).append(" (").append(code).append("): (")
		.append(x).append(", ").append(y).append(")");
		return sb.toString();
	}
}
