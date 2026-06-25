package airports.gui;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import airports.data.Airport;

public class AirportFieldPanel extends JPanel {
	private JTextField nameField = new JTextField(25), codeField = new JTextField(3),
			xField = new JTextField(4), yField = new JTextField(4);
	private JButton addButton = new JButton("Add");
	private JLabel errorLabel = new JLabel("");
	private MainWindow owner;
	
	public AirportFieldPanel(MainWindow owner) {
		this.owner = owner;
		
		setLayout(new GridLayout(3, 1));
		
		JPanel fieldPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		
		fieldPanel.add(new JLabel("Name: "));
		fieldPanel.add(nameField);
		fieldPanel.add(new JLabel("Code: "));
		fieldPanel.add(codeField);
		fieldPanel.add(new JLabel("x: "));
		fieldPanel.add(xField);
		fieldPanel.add(new JLabel("y: "));
		fieldPanel.add(yField);

		addButton.addActionListener((ae) -> {
			addAirport();
		});
		buttonPanel.add(addButton);
		errorLabel.setForeground(Color.RED);
		buttonPanel.add(errorLabel);
		
		add(new JLabel("Add airport:"));
		add(fieldPanel);
		add(buttonPanel);
	}
	
	private void addAirport() {
		try {
			errorLabel.setText("");
			errorLabel.revalidate();
			String name = nameField.getText(),
					code = codeField.getText().toUpperCase();
			if (name.length() == 0) throw new Exception("Name can't be empty!");
			if (code.length() != 3) throw new Exception("Code has to be exactly 3 letters!");
			int x = Integer.parseInt(xField.getText());
			if (x > 180 || x < -180) throw new Exception("X value has to be between -180 and 180!");
			int y = Integer.parseInt(yField.getText());
			if (y > 90 || y < -90) throw new Exception("Y value has to be between -90 and 90!");
			
			Airport newAirport = new Airport(name, code, x, y);
			for (Airport a : owner.airports) {
				if (a.equals(newAirport)) throw new Exception("Airport info overlaps with an existing one!");
			}
			
			owner.airports.add(newAirport);
			nameField.setText("");
			codeField.setText("");
			xField.setText("");
			yField.setText("");
		} catch (NumberFormatException e) {
			errorLabel.setText("X and Y have to be numbers!");
			errorLabel.revalidate();
		} catch (Exception e) {
			errorLabel.setText(e.getMessage());
			errorLabel.revalidate();
		}
	}

}
