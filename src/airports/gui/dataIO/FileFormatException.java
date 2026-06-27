package airports.gui.dataIO;

public class FileFormatException extends Exception {
	private int line;
	
	public int getLine() { return line; }
	
	public FileFormatException(int line, String message) {
		super(message);
		this.line = line;
	}
}
