package game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.Objects;

public class Bar {
	//Sets the properties of the two bars.
	private static final int WIDTH = 25;
	private static final int HEIGHT = 100;
	private static final int CPU_DEAD_ZONE = 10;
	private static final int CPU_SPEED = 3;
	private static final int PLAYER_SPEED = 10;
    //Sets the variables.
	private int x;
	private int y;
	private int velocity;
	private final Color color;
	private final boolean left;
	private final Scores scores;
	private final BufferedImage logoImage;
	private boolean colliding;
//Constructor to set default data.
	public Bar(Color color, Boolean left) {
		this(color, left, new Scores());
	}
//Constructor to set default properties when the user scores.
	public Bar(Color color, Boolean left, Scores scores) {
		this(color, left, scores, null);
	}
//Overload constructor that sets values to each variable.
	public Bar(Color color, Boolean left, Scores scores, BufferedImage logoImage) {
		this.color = color == null ? Color.WHITE : color;
		this.left = Boolean.TRUE.equals(left);
		this.scores = Objects.requireNonNull(scores, "scores");
		this.logoImage = logoImage;
		x = this.left ? 0 : Game_Driver.WIDTH - WIDTH;
		y = Game_Driver.HEIGHT / 2 - HEIGHT / 2;
	}
//Method to add points if the player or CPU misses.
	public void addPoint() {
		if (left) {
			scores.addOpponentPoint();
		} else {
			scores.addPlayerPoint();
		}
	}
//Method to get the score.
	public int getScore() {
		return left ? scores.getPlayerScore() : scores.getOpponentScore();
	}
//Method to create the bar sprite into the GUI.
	public void draw(Graphics g) {
		g.setColor(color);
		g.fillRect(x, y, WIDTH, HEIGHT);
		if (logoImage != null) {
			double scale = Math.min((double) WIDTH / logoImage.getWidth(),
					(double) HEIGHT / logoImage.getHeight());
			int logoWidth = (int) Math.round(logoImage.getWidth() * scale);
			int logoHeight = (int) Math.round(logoImage.getHeight() * scale);
			int logoX = x + (WIDTH - logoWidth) / 2;
			int logoY = y + (HEIGHT - logoHeight) / 2;
			g.drawImage(logoImage, logoX, logoY, logoWidth, logoHeight, null);
		}
//Sets up score text sprite.
		String scoreText = Integer.toString(getScore());
		Font font = new Font(Font.SANS_SERIF, Font.PLAIN, 50);
		g.setFont(font);
		int textWidth = g.getFontMetrics(font).stringWidth(scoreText);
		int padding = 25;
		int scoreX = left
				? Game_Driver.WIDTH / 2 - textWidth - padding
				: Game_Driver.WIDTH / 2 + padding;
		g.drawString(scoreText, scoreX, 50);
	}
//Method to update the ball when it interacts with the bar.
	public void update(Ball ball) {
		if (left) {
			int ballCenterY = ball.getY() + Ball.SIZE / 2;
			int barCenterY = y + HEIGHT / 2;
			int offset = ballCenterY - barCenterY;
			velocity = Math.abs(offset) <= CPU_DEAD_ZONE
					? 0
					: CPU_SPEED * Integer.signum(offset);
		}
//Determines velocity and direction of the ball when it interacts with the bar.
		y += velocity;
		y = Math.max(0, Math.min(y, Game_Driver.HEIGHT - HEIGHT));

		int ballX = ball.getX();
		int ballY = ball.getY();
		boolean overlaps = ballX + Ball.SIZE > x
				&& ballX < x + WIDTH
				&& ballY + Ball.SIZE > y
				&& ballY < y + HEIGHT;

		if (overlaps && !colliding) {
			ball.ChangeXDirection();
		}
		colliding = overlaps;
	}
//Switches the direction of the ball.
	public void switchDirection(int direction) {
		velocity = PLAYER_SPEED * Integer.signum(direction);
	}
//Stops the ball.
	public void stop() {
		velocity = 0;
	}
}
