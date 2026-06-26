package airports.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListModel;

import airports.data.Airport;
import airports.data.Flight;

public class InOutTab extends JPanel {
	ArrayList<Airport> airports = new ArrayList<>();
	DataDisplayPanel dataPanel = new DataDisplayPanel(this);
	
	public InOutTab(ArrayList<Airport> airports) {
		this.airports = airports;
		
		setLayout(new BorderLayout());
		
		JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		
		inputPanel.add(new AirportFieldPanel(this));
		inputPanel.add(new FlightFieldPanel(this));
		
		add(inputPanel, BorderLayout.CENTER);
		
		dataPanel.setPreferredSize(new Dimension(500, 0));
		add(dataPanel, BorderLayout.EAST);
	}
}
