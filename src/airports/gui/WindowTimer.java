package airports.gui;

import java.awt.BorderLayout;
import java.awt.Dialog.ModalityType;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class WindowTimer extends Thread {
	private int ticks = 0;
	private volatile boolean paused = false;
	private JFrame owner;
	
	public WindowTimer(JFrame owner) {
		this.owner = owner;
	}
	
	public synchronized void reset() {
		ticks = 0;
	}
	
	public synchronized void pause() {
		paused = true;
	}
	
	public synchronized void unpause() {
		paused = false;
		notify();
	}
	
	@Override
	public void run() {
		CloseDialog cd = new CloseDialog();
		try {
			while (!Thread.interrupted() && ticks < 60) {
				sleep(1000);
				synchronized (this) {
					ticks++;
					while (paused) {
						wait();
					}
				}
				
				if (ticks == 55) {
					cd.setVisible(true);
				}
			}
		} catch (InterruptedException e) {}
		owner.dispose();
		cd.dispose();
	}
	
	private class CloseDialog extends JDialog {
		public CloseDialog() {
			setBounds(800, 300, 350, 150);
			setTitle("Close");
			setLayout(new BorderLayout());
			
			addWindowListener(new WindowAdapter() {
				public void windowClosing(WindowEvent we) {
					WindowTimer.this.reset();
					dispose();
				}
			});

			JButton dontClose = new JButton("Yes");
			dontClose.addActionListener((ae) -> {
				WindowTimer.this.reset();
				this.dispose();
			});
			
			JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
			buttonPanel.add(dontClose);
			
			JPanel textPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
			textPanel.add(new JLabel(" Application will automatically close in 5 seconds."));
			textPanel.add(new JLabel(" Do you want to continue working?"));
			
			add(textPanel);
			add(buttonPanel, BorderLayout.SOUTH);
		}
	}
}
