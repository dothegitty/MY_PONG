package game;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class Game_Over_Driver {
	//Creates the list that track every user high scores.
	private static final List<ScoreEntry> HIGH_SCORES = new ArrayList<>();
    //Constructor to set initial values.
	public Game_Over_Driver() {
		this("Player", 0);
	}
//Constructor that sets final scores of the user on the score board.
	public Game_Over_Driver(String userName, int finalScore) {
		String displayName = userName == null || userName.trim().isEmpty()
				? "Player"
				: userName.trim();
		HIGH_SCORES.add(new ScoreEntry(displayName, finalScore));
		HIGH_SCORES.sort(Comparator.comparingInt((ScoreEntry entry) -> entry.score).reversed());
//Creates the frame for the GUI.
		JFrame frame = new JFrame("Game Over");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setLayout(new BorderLayout(12, 12));
//Creates a title that displays the words "GAME OVER".
		JLabel title = new JLabel("GAME OVER", SwingConstants.CENTER);
		title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 32));
		frame.add(title, BorderLayout.NORTH);
//Creates a center panel and a label for the final score.
		JPanel centerPanel = new JPanel(new BorderLayout(8, 8));
		JLabel finalScoreLabel = new JLabel(
				displayName + "'s final score: " + finalScore,
				SwingConstants.CENTER);
		centerPanel.add(finalScoreLabel, BorderLayout.NORTH);
//Creates a table to display the user name and their score.
		DefaultTableModel tableModel = new DefaultTableModel(
				new Object[] { "User", "Score" }, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			//Boolean to return as false so the score board can't be edited.
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		//Adds a new entry into the score board for each new user.
		for (ScoreEntry entry : HIGH_SCORES) {
			tableModel.addRow(new Object[] { entry.userName, entry.score });
		}
//Creates the table that tracks each user's score.
		JTable scoreTable = new JTable(tableModel);
		scoreTable.setFillsViewportHeight(true);
		centerPanel.add(new JScrollPane(scoreTable), BorderLayout.CENTER);
		centerPanel.setPreferredSize(new Dimension(420, 260));
		frame.add(centerPanel, BorderLayout.CENTER);
//Creates a button to bring the user back into the setup screen.
		JButton backButton = new JButton("Back to Pong Setup");
		backButton.addActionListener(event -> {
			frame.dispose();
			Pong_Setup_Driver.main(new String[0]);
		});
		JPanel buttonPanel = new JPanel();
		buttonPanel.add(backButton);
		frame.add(buttonPanel, BorderLayout.SOUTH);
//Sets the frame as visible.
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
//Creates a class for each user's name and scores.
	private static final class ScoreEntry {
		private final String userName;
		private final int score;
//Constructor to set the player's username and score.
		private ScoreEntry(String userName, int score) {
			this.userName = userName;
			this.score = score;
		}
	}
}
