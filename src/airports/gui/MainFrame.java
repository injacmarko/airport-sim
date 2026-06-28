package airports.gui;

import java.awt.AWTEvent;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.ByteOrder;
import java.util.ArrayList;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import airports.data.Airport;
import airports.gui.dataIO.InOutTab;
import airports.gui.map.MapTab;

public class MainFrame extends JFrame {
	private ArrayList<Airport> airports = new ArrayList<>();
	private WindowTimer timer;
	private InOutTab ioTab;
	private MapTab mapTab;
	
	private final static String INOUT = "Data", MAP = "Map";
	
	public MainFrame() {
		timer = new WindowTimer(this);
		ioTab = new InOutTab(airports);
		mapTab = new MapTab(airports, timer);
		
		Toolkit.getDefaultToolkit().addAWTEventListener(e -> {
			timer.reset();
		}, AWTEvent.KEY_EVENT_MASK | AWTEvent.MOUSE_EVENT_MASK | AWTEvent.MOUSE_WHEEL_EVENT_MASK);
		
		setBounds(400, 100, 1200, 850);
		setTitle("Airports");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JTabbedPane tabs = new JTabbedPane();
		
		tabs.addTab(INOUT, ioTab);
		tabs.addTab(MAP, mapTab);
		tabs.addChangeListener((ce) -> {
			if (tabs.getSelectedComponent() == mapTab) {
				mapTab.refresh();
			}
		});
		
		add(tabs);
		
		setVisible(true);
		timer.start();
	}
	
	public static void main(String args[]) {
		new MainFrame();
	}
}
