package airports.gui;

import java.awt.BorderLayout;
import java.util.ArrayList;

import javax.swing.JFrame;

import airports.data.Airport;
import airports.gui.dataIO.InOutTab;

public class MainFrame extends JFrame {
	ArrayList<Airport> airports = new ArrayList<>();
	WindowTimer timer;
	
	public MainFrame() {
		timer = new WindowTimer(this);
		
		setBounds(500, 200, 1000, 500);
		setTitle("Airports");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		add(new InOutTab(airports), BorderLayout.CENTER);
		
		setVisible(true);
		timer.start();
	}
	
	public static void main(String args[]) {
		new MainFrame();
	}
}
