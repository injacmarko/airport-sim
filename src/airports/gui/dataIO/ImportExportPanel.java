package airports.gui.dataIO;

import java.awt.Color;
import java.awt.GridLayout;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;

import airports.data.Airport;
import airports.data.Flight;
import airports.gui.WindowTimer;

public class ImportExportPanel extends JPanel {
	JButton importButton = new JButton("Import"), helpButton = new JButton("Help"),
			exportButton = new JButton("Export");
	JLabel errorLabel = new JLabel("");
	InOutTab owner;
	
	public ImportExportPanel(InOutTab owner) {
		this.owner = owner;
		
		setLayout(new GridLayout(2, 1));
		
		importButton.addActionListener((ae) -> {
			importFile();
		});
		exportButton.addActionListener((ae) -> {
			exportFile();
		});
		helpButton.addActionListener((ae) -> {
			FormatHelpDialog fhd = new FormatHelpDialog();
			fhd.setVisible(true);
		});
		
		errorLabel.setForeground(Color.RED);
		
		JPanel importPanel = new JPanel();
		importPanel.add(new JLabel("Import data from file:"));
		importPanel.add(importButton);
		importPanel.add(helpButton);
		importPanel.add(errorLabel);
		
		JPanel exportPanel = new JPanel();
		exportPanel.add(new JLabel("Export data to file:"));
		exportPanel.add(exportButton);
		
		add(importPanel);
		add(exportPanel);
	}
	
	private void importFile() {
		try {
			errorLabel.setText("");
			JFileChooser fileChooser = new JFileChooser();

			fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("JSON, CSV", "json", "csv"));
			fileChooser.setAcceptAllFileFilterUsed(false);
			
			int result = fileChooser.showOpenDialog(null);
	
			if (result != JFileChooser.APPROVE_OPTION) return;
			
			File file = fileChooser.getSelectedFile();
			if (file.getName().endsWith(".csv")) importCSV(file);
			else if (file.getName().endsWith(".json")) importJSON(file);
			else throw new Exception("Invalid file type!");
			
		} catch (JsonSyntaxException e) {
			errorLabel.setText("Invalid JSON format!");
		} catch (IOException | JsonIOException e) {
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
	
	private void exportFile() {
		try {
			errorLabel.setText("");
			JFileChooser fileChooser = new JFileChooser();
			
			fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("JSON, CSV", "json", "csv"));
			fileChooser.setAcceptAllFileFilterUsed(false);
			
			int result = fileChooser.showSaveDialog(null);
			
			if (result != JFileChooser.APPROVE_OPTION) return;
			
			File file = fileChooser.getSelectedFile();
			
			if (file.getName().endsWith(".csv")) exportCSV(file);
			else if (file.getName().endsWith(".json")) exportJSON(file);
			else {
				String name = file.getName();
				int dotIndex = name.lastIndexOf('.');

				if (dotIndex != -1) {
				    name = name.substring(0, dotIndex);
				}

				file = new File(file.getParent(), name + ".json");
				
				exportJSON(file);
			}
		} catch (IOException | JsonIOException e) {
			errorLabel.setText("Error creating file!");
		} catch (Exception e) {
			errorLabel.setText(e.getMessage());
		} finally {
			errorLabel.revalidate();
		}
	}
	
	private void importCSV(File file) throws Exception {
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
	
	private void exportCSV(File file) throws Exception {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
			bw.write("# AIRPORTS");
			bw.newLine();
			bw.write("CODE,NAME,X,Y");
			bw.newLine();
			
			for (Airport a : owner.airports) {
				StringBuilder sb = new StringBuilder();
				sb.append(a.getCode()).append(',').append(a.getName()).append(',')
				.append(a.getX()).append(',').append(a.getY());
				bw.write(sb.toString());
				bw.newLine();
			}
			
			bw.write("# FLIGHTS");
			bw.newLine();
			bw.write("FROM,TO,DEPARTURE,DURATION");
			bw.newLine();
			
			for (Airport a : owner.airports) {
				for (Flight f : a.getDepartures()) {
					StringBuilder sb = new StringBuilder();
					sb.append(f.getDeparting().getCode()).append(',').append(f.getArriving().getCode()).append(',')
					.append(f.getDepartureTime().toString()).append(',').append(f.getDuration());
					bw.write(sb.toString());
					bw.newLine();
				}
			}
		}
	}
	
	private static class AirportDTO {
	    String code;
	    String name;
	    int x;
	    int y;
	}

	private static class FlightDTO {
	    String from;
	    String to;
	    String departure;
	    int duration;
	}
	
	private static class Data {
		List<AirportDTO> airports;
		List<FlightDTO> flights;
	}
	
	private void importJSON(File file) throws Exception {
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
	
	private void exportJSON(File file) throws Exception {
		Data data = new Data();
		data.airports = new ArrayList<>();
		data.flights = new ArrayList<>();
		
		for (Airport a : owner.airports) {
			AirportDTO aDTO = new AirportDTO();
			aDTO.code = a.getCode();
			aDTO.name = a.getName();
			aDTO.x = a.getX();
			aDTO.y = a.getY();
			
			data.airports.add(aDTO);
			
			for (Flight f : a.getDepartures()) {
				FlightDTO fDTO = new FlightDTO();
				fDTO.from = f.getDeparting().getCode();
				fDTO.to = f.getArriving().getCode();
				fDTO.departure = f.getDepartureTime().toString();
				fDTO.duration = f.getDuration();
				
				data.flights.add(fDTO);
			}
		}
		
		Gson gson = new Gson();
		
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
			bw.write(gson.toJson(data));
		}
	}
}
