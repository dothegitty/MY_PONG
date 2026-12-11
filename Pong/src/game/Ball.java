package game;
//Imports GUIs.
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;
//Extends JPanel to allow for changes to the ball properties.
public class Ball extends JPanel {
	//Sets up initial ball properties.
	 private static final long serialVersionUID = 1L;
	 private static final int INITIAL_SPEED = 5;
	 private static final int PLAYER_POINTS_PER_SPEED_INCREASE = 5;
	 public static final int SIZE = 16;
	 //Sets up initial variables.
	 private int x, y;
	 private int xSpeed, ySpeed;
	 private int speed = INITIAL_SPEED;
	 private Color selectedColor;
	 private final BufferedImage logoImage;
     //Sets the ball color as white if no other color is selected.
	 public Ball() {
		 this(Color.WHITE);
	 }
     //Sets the ball color when the user selects their choice of ball color.
	 public Ball(Color selectedColor) {
		 this(selectedColor, null);
	 }
     //Sets the ball color and ball image if user types in RIC easter egg.
	 public Ball(Color selectedColor, BufferedImage logoImage) {
		 this.selectedColor = selectedColor == null ? Color.WHITE : selectedColor;
		 this.logoImage = logoImage;
		 reset();
		 setPreferredSize(new java.awt.Dimension(Game_Driver.WIDTH, Game_Driver.HEIGHT));
		 setOpaque(true);
	 }
     //Method to reset the ball when one sides scores.
	 private void reset() {
	 //Sets the x and y width and height.
		 x = Game_Driver.WIDTH/2 - SIZE/2;
		 y = Game_Driver.HEIGHT/2 - SIZE/2;
	 //Randomly accelerates the ball. 
	 xSpeed = Game_Driver.sign(Math.random()*2-1);
	 ySpeed = Game_Driver.sign(Math.random()*2-1);
	 
	 }
	 //Method to change the x direction.
	 public void ChangeXDirection() {
	//Changes the horizontal direction.
		 xSpeed *= -1;
	 }
	 //Method to change the y direction.
     public void ChangeYDirection() {
	//Changes the vertical direction.
		 ySpeed *= -1;
	 }
	 @Override
	 //Puts up the ball on screen.
	 protected void paintComponent(Graphics g) {
		 super.paintComponent(g);
		 draw(g);
	 }
     //Method to set the user's selected color.
	 public void setSelectedColor(Color selectedColor) {
		 this.selectedColor = selectedColor == null ? Color.WHITE : selectedColor;
		 repaint();
	 }
     //Method to get the user's selected color.
	 public Color getSelectedColor() {
		 return selectedColor;
	 }
     //Method to draw, or create, the ball sprite.
	 public void draw(Graphics g) {
		 if (logoImage == null) {
			 g.setColor(selectedColor);
			 g.fillOval(x, y, SIZE, SIZE);
		 } else {
			 g.drawImage(logoImage, x, y, SIZE, SIZE, null);
		 }
	 }
     //Method to update the ball properties.
     public void update(Bar bar1, Bar bar2, int playerScore) {
    	 //Increases the speed if every time the user gets 5 points.
    	 speed = INITIAL_SPEED + playerScore / PLAYER_POINTS_PER_SPEED_INCREASE;
    	 x += xSpeed * speed;
    	 y += ySpeed * speed;
 		
     //Conditional to change the y direction if the ball hits a bar.
     if(y >= Game_Driver.HEIGHT - SIZE || y <= 0) {
    	 ChangeYDirection();
     }
     //Conditionals to reset and add points when the ball is missed by either side.
     if(x >= Game_Driver.WIDTH - SIZE) {
     	 bar1.addPoint();
     	 reset();
     }
     if(x <= 0) {
    	 bar2.addPoint();
     	 reset(); 
     }
     repaint();
}
     //Method to get x.
     public int getX() {
    	 return x;
     }
     //Method to get y.
     public int getY() {
    	 return y;
     }
 }