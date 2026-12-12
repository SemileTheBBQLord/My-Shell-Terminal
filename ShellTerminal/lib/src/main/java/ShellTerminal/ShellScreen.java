package ShellTerminal;
import javax.swing.*;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;

import java.awt.*;
import java.io.*;
import java.awt.event.*;

public class ShellScreen extends JFrame implements KeyListener {
	static JTextArea terminalArea = new JTextArea(5,30);
	static JTextField terminalTextField = new JTextField();
	static JScrollPane scroll = new JScrollPane(terminalArea);
	static int x = 10;
	static int y = 18;
	static int textLine = 1;
	static String inputString = "";
	public ShellScreen() {}
	public ShellScreen(int width, int height, String title) {
		
		setTerminalAreaAndItsProperties(title);
		setTitle(title);
		setSize(width, height);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null); // Center on screen
		
	    add(scroll, BorderLayout.CENTER);
		setVisible(true);
		
	}
	void setTerminalAreaAndItsProperties(String terminalTitle) {
		terminalArea.setEditable(false);
		terminalArea.setBackground(Color.BLACK);
		terminalArea.setForeground(Color.YELLOW);
		terminalArea.setFont(new Font("Arial", Font.PLAIN, 16));

		terminalArea.setFocusable(true);
		
		terminalArea.append(terminalTitle + "\n");
		terminalArea.append("$ ");
		setupTextField(750, 20);
	}
	void setupTextField(int FieldWidth, int Fieldheight) {
		try {
		     int start = terminalArea.getLineStartOffset(textLine);
		     int end = terminalArea.getLineEndOffset(textLine);
		     String line = terminalArea.getText(start, end - start);
		     if (line.contains("$")) {
		    	 terminalTextField.setBackground(Color.BLACK);
		    	 terminalTextField.setForeground(Color.YELLOW);
		    	 terminalTextField.setBorder(BorderFactory.createLineBorder(Color.BLACK, 0));
		    	 terminalTextField.setFont(new Font("Arial", Font.PLAIN, 16));
		    	 terminalTextField.setEditable(true);
		    	 terminalTextField.setFocusable(true);
		    	 terminalTextField.addKeyListener(this);
		    	 terminalTextField.setBounds(x, y, FieldWidth, Fieldheight);
		    	 terminalArea.add(terminalTextField);
		     }
		} catch (BadLocationException e) {
			
		}
	}
	@Override
	public void keyTyped(KeyEvent keyT) {
    }

    /** Handle the key-pressed event from the text field. */
	@Override
    public void keyPressed(KeyEvent e) {
    }

    /** Handle the key-released event from the text field. */
	@Override
	public void keyReleased(KeyEvent e) {
		String keyInput = KeyEvent.getKeyText(e.getKeyCode());
		if (keyInput.contentEquals("Enter")) {
			
			try {
				readText();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
    }
	void readText() throws IOException {
		
		    String lines = terminalTextField.getText();
		    terminalArea.append(lines + "\n");
		    setInput(lines);
		    readPrompt();
		    textLine++;
		    terminalArea.append("$ ");
		    addlineTerminalField();
		
	}
	void setInput(String inputLine) {
		inputString = inputLine;
	}
	void readPrompt() throws IOException {
		commandList command = new commandList();
		String prompt = inputString.trim();
		String[] listOfWords = prompt.split("\\s+");
		command.setcommand(listOfWords);
		command.start();
	}
	void enterResult(String result) {
		terminalArea.append(result);
	}
	void addNumberLineCounter() {
		textLine++;
	}
	void addlineTerminalField(){
		y += 19;
		terminalTextField.setText("");
		terminalTextField.setLocation(x,y);
	}
}