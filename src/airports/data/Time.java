package airports.data;

public class Time {
	private int hours;
	private int minutes;
	
	public static int compare(Time t1, Time t2) {
		if (t1.hours > t2.hours) return 1;
		else if (t1.hours == t2.hours) {
			if (t1.minutes > t2.minutes) return 1;
			else if (t1.minutes == t2.minutes) return 0;
		}
		return -1;
	}
	
	public Time(int h, int m) throws Exception {
		if (h < 0 || h > 23 || m < 0 || m > 59) throw new Exception("Invalid time!");
		
		this.hours = h;
		this.minutes = m;
	}
	
	public Time(int minutes) {
		this.hours = (minutes / 60) % 24;
		this.minutes = minutes % 60;
	}
	
	public int toMinutes() {
		return hours * 60 + minutes;
	}
	
	public Time after(int duration) {
		try {
			int newM = this.toMinutes() + duration;
			int newH = (newM / 60) % 24;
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
