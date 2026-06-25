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
	public String toString() {
		return String.format("%02d:%02d", hours, minutes);
	}
}
