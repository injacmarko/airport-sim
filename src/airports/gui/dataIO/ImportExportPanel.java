package airports.gui.dataIO;

import java.awt.Color;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;

public class ImportExportPanel extends JPanel {
	JButton importButton = new JButton("Import"), helpButton = new JButton("Help");
	JLabel errorLabel = new JLabel("");
	InOutTab owner;
	
	public ImportExportPanel(InOutTab owner) {
		this.owner = owner;
		
		importButton.addActionListener((ae) -> {
			importFile();
		});
		helpButton.addActionListener((ae) -> {
			FormatHelpDialog fhd = new FormatHelpDialog();
			fhd.setVisible(true);
		});
		
		errorLabel.setForeground(Color.RED);
		
		add(new JLabel("Import data from file:"));
		add(importButton);
		add(helpButton);
		add(errorLabel);
	}
	
	private void importFile() {
		try {
			errorLabel.setText("");
			JFileChooser fileChooser = new JFileChooser();
			
			int result = fileChooser.showOpenDialog(null);
	
			if (result != JFileChooser.APPROVE_OPTION) return;
			
			File file = fileChooser.getSelectedFile();
			if (file.getName().endsWith(".csv")) getCSVData(file);
			else if (file.getName().endsWith(".json")) getJSONData(file);
			else throw new Exception("Invalid file type!");
			
		} catch (JsonSyntaxException e) {
			errorLabel.setText("Invalid JSON format!");
		} catch (JsonIOException e) {
			errorLabel.setText("Error opening file!");
		} catch (IOException e) {
			errorLabel.setText("Error opening file!");
		} catch (FileFormatException e) {
			StringBuilder sb = new StringBuilder();
			sb.append("Item ").append(e.getLine()).append(": ").append(e.getMessage());
			errorLabel.setText(sb.toString());
		} catch (Exception e) {
			errorLabel.setText(e.getMessage());
		} finally {
			errorLabel.revalidate();
		}
	}
	
	private void getCSVData(File file) throws Exception {
		try (BufferedReader br = new BufferedReader(new FileReader(file))) {
			String line;

			int i = 0;
			int itemNum = 1;
			while ((line = br.readLine()) != null) {
			    if (line.startsWith("#")) {
			    	i++;
			    	continue;
			    }
			    if (i == 1 || i == 3) {
			    	i++;
			    	continue;
			    }
			    
			    String items[] = line.split(",");
			    if (i == 2) {
			        if (items.length != 4)
			        	throw new FileFormatException(itemNum, "Invalid CSV airport format!");
			        
			        try {
			        	owner.dataPanel.addAirport(items[1], items[0],
			        			Integer.parseInt(items[2]), Integer.parseInt(items[3]));
			        } catch (NumberFormatException e) {
			        	throw new FileFormatException(itemNum, "X and Y have to be numbers!");
			        } catch (Exception e) {
			        	throw new FileFormatException(itemNum, e.getMessage());
			        }
			    }
			    else {
			    	if (items.length != 4)
			    		throw new FileFormatException(itemNum, "Invalid CSV flight format!");
			    	
			    	String[] time = items[2].split(":");
			    	if (time.length != 2)
			    		throw new FileFormatException(itemNum, "Invalid time format: HH:MM");
			    	
			    	try {
			    		owner.dataPanel.addFlight(items[0], items[1],
			    				Integer.parseInt(time[0]), Integer.parseInt(time[1]), Integer.parseInt(items[3]));
			    	} catch (NumberFormatException e) {
			        	throw new FileFormatException(itemNum, "X and Y have to be numbers!");
			        } catch (Exception e) {
			    		throw new FileFormatException(itemNum, e.getMessage());
			    	}
			    }
			    itemNum++;
			}
		}
	}
	
	private void getJSONData(File file) throws Exception {
		class AirportDTO {
		    String code;
		    String name;
		    int x;
		    int y;
		}

		class FlightDTO {
		    String from;
		    String to;
		    String departure;
		    int duration;
		}
		
		class Data {
			List<AirportDTO> airports;
			List<FlightDTO> flights;
		}
		
		Gson gson = new Gson();
		Data data;
		
		try (BufferedReader br = new BufferedReader(new FileReader(file))) {
			data = gson.fromJson(br, Data.class);
		}
		
		int itemNum = 1;
		for (AirportDTO a : data.airports) {
			try {
				owner.dataPanel.addAirport(a.name, a.code, a.x, a.y);
			} catch (NumberFormatException e) {
	        	throw new FileFormatException(itemNum, "X and Y have to be numbers!");
	        } catch (Exception e) {
	    		throw new FileFormatException(itemNum, e.getMessage());
	    	}
			itemNum++;
		}
		for (FlightDTO f : data.flights) {
			String time[] = f.departure.split(":");
			try {
				owner.dataPanel.addFlight(f.from, f.to, Integer.parseInt(time[0]),
						Integer.parseInt(time[1]), f.duration);
			} catch (NumberFormatException e) {
	        	throw new FileFormatException(itemNum, "X and Y have to be numbers!");
	        } catch (Exception e) {
	    		throw new FileFormatException(itemNum, e.getMessage());
	    	}
			itemNum++;
		}
	}
}
