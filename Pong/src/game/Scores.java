package game;

public class Scores {
	//Sets up score limit for a game over.
	private static final int OPPONENT_SCORE_LIMIT = 10;
    //Creates player and opponent score variables.
	private int playerScore;
	private int opponentScore;
    //Method to add a point for the player
	public void addPlayerPoint() {
		playerScore++;
	}
    //Method to add a point for the CPU if the player misses.
	public void addOpponentPoint() {
		opponentScore++;
	}
    //Method to get the Player Score.
	public int getPlayerScore() {
		return playerScore;
	}
    //Method to get the opponent score.
	public int getOpponentScore() {
		return opponentScore;
	}
    //Boolean to determine if the game is over.
	public boolean isGameOver() {
		return opponentScore >= OPPONENT_SCORE_LIMIT;
	}
}
