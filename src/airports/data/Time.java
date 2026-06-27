package airports.data;

public class Time {
	private int hours;
	private int minutes;
	
	public Time(int hours, int minutes) {
		this.hours = hours;
		this.minutes = minutes;
	}
	
	public Time after(int duration) {
		int newH = duration / 60;
		int newM = duration % 60;
		return new Time(hours+newH, minutes+newM);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
		if (obj == this) return true;
		if (!(obj instanceof Time)) return false;
		Time t = (Time)obj;
		return hours == t.hours && minutes == t.minutes;
	}
	
	@Override
	public String toString() {
		return String.format("%02d:%02d", hours, minutes);
	}
}
