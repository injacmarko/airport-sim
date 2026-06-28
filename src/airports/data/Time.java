package airports.data;

public class Time {
	private int hours;
	private int minutes;
	
	public Time(int h, int m) throws Exception {
		if (h < 0 || h > 23 || m < 0 || m > 59) throw new Exception("Invalid time!");
		
		this.hours = h;
		this.minutes = m;
	}
	
	public Time after(int duration) {
		try {
			int newM = minutes + duration;
			int newH = (hours + newM / 60) % 24;
			newM %= 60;
			return new Time(newH, newM);
		} catch (Exception e) {}
		return null;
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
