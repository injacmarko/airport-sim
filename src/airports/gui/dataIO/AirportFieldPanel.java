package airports.gui.dataIO;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import airports.data.Airport;
import airports.gui.WindowTimer;

public class AirportFieldPanel extends JPanel {
	private JTextField nameField = new JTextField(15), codeField = new JTextField(3),
			xField = new JTextField(4), yField = new JTextField(4);
	private JButton addButton = new JButton("Add");
	private JLabel errorLabel = new JLabel("");
	private InOutTab owner;
	
	public AirportFieldPanel(InOutTab owner) {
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
			String name = nameField.getText(),
					code = codeField.getText().toUpperCase();
			int x = Integer.parseInt(xField.getText());
			int y = Integer.parseInt(yField.getText());
			
			owner.dataPanel.addAirport(name, code, x, y);
			
			nameField.setText("");
			codeField.setText("");
			xField.setText("");
			yField.setText("");
		} catch (NumberFormatException e) {
			errorLabel.setText("X and Y have to be numbers!");
		} catch (Exception e) {
			errorLabel.setText(e.getMessage());
		} finally {
			errorLabel.revalidate();
		}
	}

}
