package game;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.awt.image.BufferStrategy;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
//Extends Canvas to implement a runnable and key listener, or user game play.
public class Game_Driver extends Canvas implements Runnable, KeyListener {
	private static final long serialVersionUID = 1L;
    //Sets the width and height of the playing field.
	public static final int WIDTH = 800;
	public static final int HEIGHT = 600;
    //Sets up variables on playing field.
	private final Ball ball;
	private final Bar bar1;
	private final Bar bar2;
	private final Scores scores;
	private final String userName;
	private final JFrame frame;
	private volatile boolean running;
	private Thread gameThread;
//Runs the code that creates the GUI.
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new Game_Driver());
	}
//Sets default colors if nothing is typed in.
	public Game_Driver() {
		this(Color.WHITE, Color.WHITE);
	}
//Sets user input name and ball and bar colors.
	public Game_Driver(Color ballColor, Color barColor) {
		this(ballColor, barColor, "Player");
	}
//Sets the RIC image easter egg if conditions are met.
	public Game_Driver(Color ballColor, Color barColor, String userName) {
		this.userName = userName == null || userName.trim().isEmpty()
				? "Player"
				: userName.trim();
		BufferedImage logoImage = isRhodeIslandCollegeUser(this.userName)
				? loadLogoImage()
				: null;

		ball = new Ball(ballColor, logoImage);
		scores = new Scores();
		bar1 = new Bar(barColor, true, scores, logoImage);
		bar2 = new Bar(barColor, false, scores, logoImage);

		setPreferredSize(new Dimension(WIDTH, HEIGHT));
		setMaximumSize(new Dimension(WIDTH, HEIGHT));
		setMinimumSize(new Dimension(WIDTH, HEIGHT));
		setFocusable(true);
		addKeyListener(this);

		frame = new JFrame("Pong");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setResizable(false);
		frame.add(this);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.addWindowListener(new java.awt.event.WindowAdapter() {
			@Override
			public void windowClosing(java.awt.event.WindowEvent event) {
				stop();
			}
		});
		frame.setVisible(true);
		SwingUtilities.invokeLater(this::requestFocusInWindow);
		start();
	}
//Boolean method to check if the user typed the RIC easter egg as their user name.
	private static boolean isRhodeIslandCollegeUser(String userName) {
		return "Rhode Island College".equalsIgnoreCase(userName)
				|| "RIC".equalsIgnoreCase(userName);
	}
//Method to load the RIC image into the code.
	private static BufferedImage loadLogoImage() {
		try (InputStream logoStream = Game_Driver.class
				.getResourceAsStream("/game/Rhodeisland_college_logo.png")) {
			if (logoStream == null) {
				throw new IllegalStateException("Rhode Island College logo resource was not found.");
			}
			BufferedImage logoImage = ImageIO.read(logoStream);
			if (logoImage == null) {
				throw new IllegalStateException("Rhode Island College logo resource is not a supported image.");
			}
			return logoImage;
		} catch (IOException e) {
			throw new IllegalStateException("Unable to load the Rhode Island College logo resource.", e);
		}
	}

	@Override
	//Method that runs the GUI and tracks how long it is up on screen.
	public void run() {
		createBufferStrategy(3);
		BufferStrategy buffer = getBufferStrategy();
		long lastTime = System.nanoTime();
		final double frameTime = 1_000_000_000.0 / 60.0;
		double delta = 0;

		while (running) {
			long now = System.nanoTime();
			delta += (now - lastTime) / frameTime;
			lastTime = now;

			if (delta >= 1) {
				update();
				if (running) {
					draw(buffer);
				}
				delta--;
			}
		}
	}
//Method to set up the sprites in the GUI.
	private void draw(BufferStrategy buffer) {
		do {
			do {
				Graphics g = buffer.getDrawGraphics();
				try {
					g.setColor(Color.BLACK);
					g.fillRect(0, 0, WIDTH, HEIGHT);
					ball.draw(g);
					bar1.draw(g);
					bar2.draw(g);
				} finally {
					g.dispose();
				}
			} while (buffer.contentsRestored());
			buffer.show();
		} while (buffer.contentsLost());
	}
//Updates the GUI whenever the player scores, misses, or reaches game over.
	private void update() {
		ball.update(bar1, bar2, scores.getPlayerScore());
		bar1.update(ball);
		bar2.update(ball);
		//Conditional to check if the CPU score is enough to trigger a game over.
		if (scores.isGameOver()) {
			running = false;
			SwingUtilities.invokeLater(() -> {
				frame.dispose();
				new Game_Over_Driver(userName, bar1.getScore());
			});
		}
	}
//Method to start running the GUI.
	public synchronized void start() {
		if (running) {
			return;
		}
		running = true;
		gameThread = new Thread(this, "Pong-Game-Loop");
		gameThread.start();
	}
//Method to change to another GUI.
	public synchronized void stop() {
		running = false;
		if (gameThread == null || gameThread == Thread.currentThread()) {
			return;
		}
		try {
			gameThread.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
//Method to update score board.
	public static int sign(double value) {
		return value >= 0 ? 1 : -1;
	}

	@Override
	//Method to allow user input and CPU input.
	public void keyPressed(KeyEvent event) {
		switch (event.getKeyCode()) {
		//Bar goes up when up is pressed.
		case KeyEvent.VK_UP:
			bar2.switchDirection(-1);
			break;
		//Bar goes down when down is pressed.
		case KeyEvent.VK_DOWN:
			bar2.switchDirection(1);
			break;
		default:
			break;
		}
	}

	@Override
	//Method to end user input when buttons are not pressed.
	public void keyReleased(KeyEvent event) {
		switch (event.getKeyCode()) {
		//Stops previous method when user stops pressing either up or down key.
		case KeyEvent.VK_UP:
		case KeyEvent.VK_DOWN:
			bar2.stop();
			break;
		default:
			break;
		}
	}

	@Override
	public void keyTyped(KeyEvent event) {
	}
}
