package airports.gui.map;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Point;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import airports.data.Airport;
import airports.gui.WindowTimer;

public class MapTab extends JPanel {
	private ArrayList<Airport> airports;
	private HashMap<Airport, Boolean> airportsMap = new HashMap<>();
	private JPanel checkBoxPanel = new JPanel();
	private JButton startSim = new JButton("Start"), pauseSim = new JButton("Pause"),
			resetSim = new JButton("Reset");
	private Map map;
	private FlightSimulator flightSimulator;
	
	public MapTab(ArrayList<Airport> airports, WindowTimer timer) {
		this.airports = airports;
		map = new Map(airportsMap, timer);
		
		JLabel timeLabel = new JLabel("00:00");
		flightSimulator = new FlightSimulator(map, timeLabel);
		
		setLayout(new BorderLayout());

		checkBoxPanel.setLayout(new BoxLayout(checkBoxPanel, BoxLayout.Y_AXIS));
		
		startSim.addActionListener((ae) -> {
			timer.pause();
			flightSimulator.start();
			startSim.setEnabled(false);
		});
		pauseSim.addActionListener((ae) -> {
			if (flightSimulator.isPaused()) {
				timer.pause();
				flightSimulator.unpause();
				map.unpauseFlights();
				pauseSim.setText("Pause");
			} else {
				timer.unpause();
				flightSimulator.pause();
				map.pauseFlights();
				pauseSim.setText("Unpause");
			}
		});
		resetSim.addActionListener((ae) -> {
			timer.unpause();
			flightSimulator.interrupt();
			flightSimulator = new FlightSimulator(map, timeLabel);
			flightSimulator.populate(airports);
			map.clearActiveFlights();
			pauseSim.setText("Pause");
			timeLabel.setText("00:00");
			startSim.setEnabled(true);
		});

		JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		buttonsPanel.add(startSim);
		buttonsPanel.add(pauseSim);
		buttonsPanel.add(resetSim);
		buttonsPanel.add(timeLabel);
		
		JScrollPane mapPane = new JScrollPane(map);
		
		int x = (Map.BASE_WIDTH - mapPane.getViewport().getWidth()) / 2;
		int y = (Map.BASE_HEIGHT - mapPane.getViewport().getHeight()) / 3;
		mapPane.getViewport().setViewPosition(new Point(x, y));
		
		add(new JScrollPane(checkBoxPanel), BorderLayout.EAST);
		add(new JScrollPane(map), BorderLayout.CENTER);
		add(buttonsPanel, BorderLayout.SOUTH);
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
