package airports.data;

public class Flight {
	private Airport departing;
	private Airport arriving;
	private Time departureTime;
	private int duration;
	
	public Flight(Airport departing, Airport arriving, int h, int m, int duration) {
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

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(departing.getCode()).append(" -> ").append(arriving.getCode()).append(": ")
		.append(departureTime.toString()).append(" - ").append(departureTime.after(duration).toString());
		return sb.toString();
	}
}
