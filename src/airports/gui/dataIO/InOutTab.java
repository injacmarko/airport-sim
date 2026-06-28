package airports.gui.dataIO;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.util.ArrayList;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListModel;

import airports.data.Airport;
import airports.data.Flight;
import airports.gui.WindowTimer;

public class InOutTab extends JPanel {
	ArrayList<Airport> airports = new ArrayList<>();
	DataDisplayPanel dataPanel = new DataDisplayPanel(this);
	
	public InOutTab(ArrayList<Airport> airports) {
		this.airports = airports;
		
		setLayout(new BorderLayout());
		
		JPanel inputPanel = new JPanel(new GridLayout(3, 1));
		
		inputPanel.add(new AirportFieldPanel(this));
		inputPanel.add(new FlightFieldPanel(this));
		
		inputPanel.add(new ImportExportPanel(this));
		
		add(inputPanel, BorderLayout.CENTER);
		
		dataPanel.setPreferredSize(new Dimension(500, 0));
		add(dataPanel, BorderLayout.EAST);
	}
}
