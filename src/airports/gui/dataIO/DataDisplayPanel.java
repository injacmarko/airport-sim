package airports.gui.dataIO;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import airports.data.Airport;
import airports.data.Flight;

public class DataDisplayPanel extends JPanel {
	private DefaultListModel<Airport> airportsDisplay = new DefaultListModel<>();
	private DefaultListModel<Flight> departuresDisplay = new DefaultListModel<>(),
			arrivalsDisplay = new DefaultListModel<>();
	
	JList<Airport> airList = new JList<>(airportsDisplay);
	JList<Flight> depList = new JList<>(departuresDisplay),
			arrList = new JList<>(arrivalsDisplay);
	
	private InOutTab owner;
	
	public DataDisplayPanel(InOutTab owner) {
		this.owner = owner;
		
		setLayout(new GridLayout(1, 2));
		
		JPanel left = new JPanel(new BorderLayout());
		JPanel right = new JPanel(new GridLayout(2, 1));
		
		airList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		airList.clearSelection();
		airList.addListSelectionListener((se) -> {
			displayFlights();
		});
		
		left.add(new JLabel("Airports:"), BorderLayout.NORTH);
		left.add(new JScrollPane(airList), BorderLayout.CENTER);
		
		JPanel top = new JPanel(new BorderLayout());
		JPanel bottom = new JPanel(new BorderLayout());
		
		top.add(new JLabel("Departures:"), BorderLayout.NORTH);
		top.add(new JScrollPane(depList), BorderLayout.CENTER);
		bottom.add(new JLabel("Arrivals:"), BorderLayout.NORTH);
		bottom.add(new JScrollPane(arrList), BorderLayout.CENTER);
		right.add(top);
		right.add(bottom);

		add(left);
		add(right);
	}
	
	public void displayFlights() {
		departuresDisplay.clear();
		arrivalsDisplay.clear();
		Airport a = airList.getSelectedValue();
		
		for (Flight f : a.getDepartures()) {
			departuresDisplay.addElement(f);
		}
		
		for (Flight f : a.getArrivals()) {
			arrivalsDisplay.addElement(f);
		}
	}
	
	public void addAirport(String name, String code, int x, int y) throws Exception {
		if (name.length() == 0) throw new Exception("Name can't be empty!");
		if (code.length() != 3) throw new Exception("Code has to be exactly 3 letters!");
		if (x > 180 || x < -180) throw new Exception("X value has to be between -180 and 180!");
		if (y > 90 || y < -90) throw new Exception("Y value has to be between -90 and 90!");
		
		Airport a = new Airport(name, code, x, y);
		if (!owner.airports.contains(a)) {
			for (Airport el : owner.airports) {
				if (a.overlaps(el)) throw new Exception("Airport info overlaps with existing one!");
			}
			owner.airports.add(a);
			airportsDisplay.addElement(a);
		}
	}
	
	public void addFlight(String codeFrom, String codeTo, int h, int m, int duration) throws Exception {
		if (codeFrom.length() != 3 || codeTo.length() != 3) throw new Exception("Invalid airport codes!");
		if (codeFrom.equals(codeTo)) throw new Exception("Cannot create flight to the same airport!");

		if (h < 0 || h > 23 || m < 0 || m > 59) throw new Exception("Invalid time!");
		if (duration < 0) throw new Exception("Invalid duration!");
		
		Airport from = null, to = null;
		int found = 0;
		for (Airport a : owner.airports) {
			if (a.getCode().equals(codeFrom)) {
				from = a;
				found++;
			}
			if (a.getCode().equals(codeTo)) {
				to = a;
				found++;
			}
			if (found == 2) break;
		}
		if (from == null || to == null) throw new Exception("Invalid airport codes!");
		
		Flight f = new Flight(from, to, h, m, duration);
		if (!from.getDepartures().contains(f)) from.addDeparture(f);
		if (!to.getArrivals().contains(f)) to.addArrival(f);
	}
}
