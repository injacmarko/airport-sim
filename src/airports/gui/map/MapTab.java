package airports.gui.map;

import java.awt.BorderLayout;
import java.util.ArrayList;

import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import airports.data.Airport;

public class MapTab extends JPanel {
	ArrayList<Airport> airports;
	JPanel checkBoxPanel = new JPanel();
	Map map;
	
	public MapTab(ArrayList<Airport> airports) {
		this.airports = airports;
		map = new Map(this);
		setLayout(new BorderLayout());

		checkBoxPanel.setLayout(new BoxLayout(checkBoxPanel, BoxLayout.Y_AXIS));

		JScrollPane scrollPane = new JScrollPane(checkBoxPanel);
		add(scrollPane, BorderLayout.EAST);
		add(map, BorderLayout.CENTER);
	}
	
	public void refresh() {
		checkBoxPanel.removeAll();
		
		for (Airport a : airports) {
			JCheckBox cb = new JCheckBox(a.toString());
			cb.setSelected(true);
			checkBoxPanel.add(cb);
		}
		
		map.repaint();
	}
}
