package airports.gui.dataIO;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextArea;

public class FormatHelpDialog extends JDialog {
	private String csvMessage = "CSV File format:\n# AIRPORTS\nCODE,NAME,X,Y\n..."
			+ "\n# FLIGHTS\nFROM,TO,DEPARTURE,DURATION\n...",
			jsonMessage = "JSON File format:\n{\n\"airports\": [\n{\"code\": \"\", "
					+ "\"name\": \"\", \"x\": \"\", \"y\": \"\"},\n...\n],\n"
					+ "\"flights\": [\n{\"from\": \"\", \"to\": \"\", "
					+ "\"departure\": \"\", \"duration\": \"\"},\n...\n]\n}";
	
	public FormatHelpDialog() {
		setModalityType(ModalityType.APPLICATION_MODAL);
		
		setTitle("Format Help");
		setBounds(700, 300, 450, 300);

		JTextArea msgArea = new JTextArea(csvMessage);
		JComboBox<String> choice = new JComboBox<>();
		choice.addItem("CSV");
		choice.addItem("JSON");
		choice.setSelectedIndex(0);
		choice.addActionListener((ae) -> {
			if (choice.getSelectedIndex() == 0)
				msgArea.setText(csvMessage);
			else msgArea.setText(jsonMessage);
		});
		
		msgArea.setEditable(false);
		msgArea.setFont(new Font("Arial", Font.BOLD, 16));
		msgArea.setFocusable(false);
		add(choice, BorderLayout.NORTH);
		add(msgArea);
	}
}
