package airports.data;

public class Flight {
	private Airport departing;
	private Airport arriving;
	private Time departureTime;
	private int duration;
	
	public Flight(Airport departing, Airport arriving, int h, int m, int duration) throws Exception {
		if (duration < 0) throw new Exception("Invalid duration!");
		
		this.departing = departing;
		this.arriving = arriving;
		this.departureTime = new Time(h, m);
		this.duration = duration;
	}

	public String getDepartingCode() {
		return departing.getCode();
	}
	
	public String getArrivingCode() {
		return arriving.getCode();
	}
	
	public Time getDepartureTime() {
		return departureTime;
	}
	
	public int getDuration() {
		return duration;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
		if (obj == this) return true;
		if (!(obj instanceof Flight)) return false;
		Flight f = (Flight)obj;
		return departing.equals(f.departing) && arriving.equals(f.arriving)
				&& departureTime.equals(f.departureTime) && duration == f.duration;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(departing.getCode()).append(" -> ").append(arriving.getCode()).append(": ")
		.append(departureTime.toString()).append(" - ").append(departureTime.after(duration).toString());
		return sb.toString();
	}
}
