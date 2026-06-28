package airports.gui.dataIO;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import airports.data.Airport;
import airports.data.Flight;
import airports.gui.WindowTimer;

public class FlightFieldPanel extends JPanel {
	private JTextField departingField = new JTextField(3), arrivingField = new JTextField(3),
			hrsField = new JTextField(3), minsField = new JTextField(3),
			durationField = new JTextField(4);
	private JButton addButton = new JButton("Add");
	private JLabel errorLabel = new JLabel("");
	private InOutTab owner;
	
	public FlightFieldPanel(InOutTab owner) {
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
			String codeFrom = departingField.getText().toUpperCase(),
					codeTo = arrivingField.getText().toUpperCase();
			int h = Integer.parseInt(hrsField.getText()),
					m = Integer.parseInt(minsField.getText()),
					duration = Integer.parseInt(durationField.getText());
			
			owner.dataPanel.addFlight(codeFrom, codeTo, h, m, duration);
			
			departingField.setText("");
			arrivingField.setText("");
			hrsField.setText("");
			minsField.setText("");
			durationField.setText("");
		} catch (NumberFormatException e) {
			errorLabel.setText("Time and duration have to be numbers!");
		} catch (Exception e) {
			errorLabel.setText(e.getMessage());
		} finally {
			errorLabel.revalidate();
		}
	}
}
