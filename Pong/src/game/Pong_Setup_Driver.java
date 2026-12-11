package game;

import javax.swing.*;
import java.awt.*;

public class Pong_Setup_Driver {
	//Sets up basic frames.
	private JFrame mainFrame;
	private JLabel headerLabel;
	private JLabel statusLabel;
	private JPanel formPanel;
	private Color ballColor = Color.WHITE;
	private Color barColor = Color.WHITE;
//Run the preparation method.
	public Pong_Setup_Driver() {
		PreparePongGUI();
	}
//Preparation method
	private void PreparePongGUI() {
		//Sets up the basics of the main frame.
		mainFrame = new JFrame("Pong Setup");
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.setLayout(new BorderLayout(10, 10));
        //Sets up header and status labels and the form panel.
		headerLabel = new JLabel("Pong", JLabel.CENTER);
		statusLabel = new JLabel("Enter your details, then select Play.", JLabel.CENTER);
		formPanel = new JPanel(new GridLayout(0, 2, 8, 8));
		formPanel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        //Adds panels and labels into the main frame.
		mainFrame.add(headerLabel, BorderLayout.NORTH);
		mainFrame.add(formPanel, BorderLayout.CENTER);
		mainFrame.add(statusLabel, BorderLayout.SOUTH);
	}
//Method to implement the GUI.
	private void CreateImplementGUI() {
		//Creates a label and text field for the player to enter their User Name.
		JLabel lblUserName = new JLabel("User Name:");
		JTextField txtUserName = new JTextField(20);
        //Creates a label and color swatch for the player to select their ball color.
		JLabel lblBallColor = new JLabel("Color of Ball:");
		JButton ballColorSwatch = createColorSwatch("Choose ball color");
		ballColorSwatch.addActionListener(e -> chooseColor(ballColorSwatch, "Choose Ball Color"));
        //Creates a label and color swatch for the player to select their bar color.
		JLabel lblBarColor = new JLabel("Color of Bar:");
		JButton barColorSwatch = createColorSwatch("Choose bar color");
		barColorSwatch.addActionListener(e -> chooseColor(barColorSwatch, "Choose Bar Color"));
        //Creates a play button once the user puts their user name, ball color, and bar color.
		JButton playButton = new JButton("Play!");
		playButton.addActionListener(e -> {
			//String to get the user name from the user.
			String userName = txtUserName.getText().trim();
			if (userName.isEmpty()) {
				statusLabel.setText("Please enter a user name.");
				return;
			}
            //Create a Person instance and set up values individually.
			UserInput userInput = new UserInput();
			userInput.SetUserName(userName);
			statusLabel.setText("Setup complete for " + userInput.GetUserName() + ".");
			openPongGame(userInput.GetUserName());
		});
        //Adds labels, text boxes, play button, and color swatches to the form panel.
		formPanel.add(lblUserName);
		formPanel.add(txtUserName);
		formPanel.add(lblBallColor);
		formPanel.add(ballColorSwatch);
		formPanel.add(lblBarColor);
		formPanel.add(barColorSwatch);
		formPanel.add(new JLabel());
		formPanel.add(playButton);
       //Makes the main frame visible.
		mainFrame.pack();
		mainFrame.setLocationRelativeTo(null);
		mainFrame.setVisible(true);
	}
//Creates color swatch to be used when needed.
	private JButton createColorSwatch(String accessibleName) {
		JButton swatch = new JButton();
		swatch.setBackground(Color.WHITE);
		swatch.setOpaque(true);
		swatch.setContentAreaFilled(true);
		swatch.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
		swatch.setPreferredSize(new Dimension(80, 28));
		swatch.getAccessibleContext().setAccessibleName(accessibleName);
		return swatch;
	}
//Allows user to select color in color swatch.
	private void chooseColor(JButton swatch, String title) {
		Color selectedColor = JColorChooser.showDialog(mainFrame, title, swatch.getBackground());
		if (selectedColor != null) {
			swatch.setBackground(selectedColor);
			if (title.equalsIgnoreCase("Choose Ball Color")) {
				ballColor = selectedColor;
			} else if (title.equalsIgnoreCase("Choose Bar Color")) {
				barColor = selectedColor;
			}
		}
	}
//Opens the Swing game window after setup is complete.
	private void openPongGame(String userName) {
		mainFrame.dispose();
		new Game_Driver(ballColor, barColor, userName);
	}
//Runs everything.
	public static void main(String[] args) {
		//
		SwingUtilities.invokeLater(() -> {
			//Creates new driver the runs the setup method.
			Pong_Setup_Driver setupDriver = new Pong_Setup_Driver();
			//Runs the CreateImplementGUI after the prepare Pong method.
			setupDriver.CreateImplementGUI();
		});
	}
}

