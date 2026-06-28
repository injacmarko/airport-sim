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

public class MainFrame extends JFrame {
	private ArrayList<Airport> airports = new ArrayList<>();
	private WindowTimer timer;
	
	private final static String INOUT = "Data";
	
	public MainFrame() {
		timer = new WindowTimer(this);
		
		Toolkit.getDefaultToolkit().addAWTEventListener(e -> {
			timer.reset();
		}, AWTEvent.KEY_EVENT_MASK | AWTEvent.MOUSE_EVENT_MASK | AWTEvent.MOUSE_WHEEL_EVENT_MASK);
		
		setBounds(500, 200, 1000, 500);
		setTitle("Airports");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JTabbedPane tabs = new JTabbedPane();
		
		tabs.addTab(INOUT, new InOutTab(airports));
		
		add(tabs);
		
		setVisible(true);
		timer.start();
	}
	
	public static void main(String args[]) {
		new MainFrame();
	}
}
