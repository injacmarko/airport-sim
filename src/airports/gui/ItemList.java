package airports.gui;

import java.util.ArrayList;

import javax.swing.DefaultListModel;
import javax.swing.JList;

import airports.data.Airport;

public class ItemList<T> extends JList<T> {
	private ArrayList<T> items = new ArrayList<>();
	private DefaultListModel<T> itemsUi = new DefaultListModel<>();
	
	public ItemList() {
		setModel(itemsUi);
	}
	
	public void add(T e) {
		items.add(e);
		itemsUi.addElement(e);
	}
	
	public boolean contains(T e) {
		for (T t : items) {
			if (e.equals(t)) return true;
		}
		
		return false;
	}
}
