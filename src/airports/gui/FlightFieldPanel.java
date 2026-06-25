package airports.gui;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import airports.data.Airport;
import airports.data.Flight;

public class FlightFieldPanel extends JPanel {
	private JTextField departingField = new JTextField(3), arrivingField = new JTextField(3),
			hrsField = new JTextField(3), minsField = new JTextField(3),
			durationField = new JTextField(4);
	private JButton addButton = new JButton("Add");
	private JLabel errorLabel = new JLabel("");
	private MainWindow owner;
	
	public FlightFieldPanel(MainWindow owner) {
		this.owner = owner;
		
		setLayout(new GridLayout(3, 1));
		
		JPanel fieldPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		
		fieldPanel.add(new JLabel("From: "));
		fieldPanel.add(departingField);
		fieldPanel.add(new JLabel("To: "));
		fieldPanel.add(arrivingField);
		fieldPanel.add(new JLabel("Time: "));
		fieldPanel.add(hrsField);
		fieldPanel.add(new JLabel(":"));
		fieldPanel.add(minsField);
		fieldPanel.add(new JLabel("Duration: "));
		fieldPanel.add(durationField);

		addButton.addActionListener((ae) -> {
			addFlight();
		});
		buttonPanel.add(addButton);
		errorLabel.setForeground(Color.RED);
		buttonPanel.add(errorLabel);
		
		add(new JLabel("Add flight (Use airport codes):"));
		add(fieldPanel);
		add(buttonPanel);
	}
	
	private void addFlight() {
		try {
			errorLabel.setText("");
			errorLabel.revalidate();
			String codeFrom = departingField.getText(),
					codeTo = arrivingField.getText();
			if (codeFrom.length() != 3 || codeTo.length() != 3) throw new Exception("Invalid airport codes!");
			int h = Integer.parseInt(hrsField.getText()),
					m = Integer.parseInt(minsField.getText()),
					duration = Integer.parseInt(durationField.getText());
			if (h < 0 || h > 23 || m < 0 || m > 59) throw new Exception("Invalid time!");
			if (duration < 0) throw new Exception("Invalid duration!");
			Airport from = null, to = null;
			int found = 0;
			for (Airport a : owner.airports) {
				if (a.code() == codeFrom) {
					from = a;
					found++;
				}
				if (a.code() == codeTo) {
					to = a;
					found++;
				}
				if (found == 2) break;
			}
			if (from == null || to == null) throw new Exception("Invalid airport codes!");
			
			Flight newFlight = new Flight(from, to, h, m, duration);
			from.addDeparture(newFlight);
			to.addArrival(newFlight);
			
			departingField.setText("");
			arrivingField.setText("");
			hrsField.setText("");
			minsField.setText("");
			durationField.setText("");
		} catch (NumberFormatException e) {
			errorLabel.setText("Time and duration have to be numbers!");
			errorLabel.revalidate();
		} catch (Exception e) {
			errorLabel.setText(e.getMessage());
			errorLabel.revalidate();
		}
	}
}
