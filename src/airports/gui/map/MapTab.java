package airports.gui.map;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import airports.data.Airport;
import airports.gui.WindowTimer;

public class MapTab extends JPanel {
	private ArrayList<Airport> airports;
	private HashMap<Airport, Boolean> airportsMap = new HashMap<>();
	private JPanel checkBoxPanel = new JPanel();
	private Map map;
	private FlightSimulator flightSimulator;
	
	public MapTab(ArrayList<Airport> airports, WindowTimer timer) {
		this.airports = airports;
		map = new Map(airportsMap, timer);
		flightSimulator = new FlightSimulator(map);
		
		setLayout(new BorderLayout());

		checkBoxPanel.setLayout(new BoxLayout(checkBoxPanel, BoxLayout.Y_AXIS));

		add(new JScrollPane(checkBoxPanel), BorderLayout.EAST);
		
		add(map, BorderLayout.CENTER);
	}
	
	public void refresh() {
		checkBoxPanel.removeAll();
		
		for (Airport a : airports) {
			airportsMap.put(a, true);
			JCheckBox cb = new JCheckBox(a.toString());
			cb.setSelected(true);
			cb.addActionListener((ae) -> {
				airportsMap.put(a, cb.isSelected());
				map.repaint();
			});
			checkBoxPanel.add(cb);
		}
		
		flightSimulator.populate(airports);
		map.repaint();
	}
}
