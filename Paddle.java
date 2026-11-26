
import java.awt.*;
import java.awt.event.*;
public class Paddle extends Rectangle {
  int paddle_id;
  int paddle_speed = 10;
  int ySpeed;
  Paddle(int x_pos, int y_pos, int PADDLE_WIDTH, int PADDLE_HEIGHT,
         int paddle_id) {
    super(x_pos, y_pos, PADDLE_WIDTH, PADDLE_HEIGHT); // rectangle properties
    this.paddle_id = paddle_id;
  }

  public void keyPressed(KeyEvent e) {
    switch (paddle_id) {
    case 1: // player1 W/S key
      if (e.getKeyCode() == KeyEvent.VK_W) {
        setYDirection(-paddle_speed);
        move();
      }
      if (e.getKeyCode() == KeyEvent.VK_S) {
        setYDirection(paddle_speed);
        move();
      }
      break;
    case 2: // player2 UP/DOWN Arrow
      if (e.getKeyCode() == KeyEvent.VK_UP) {
        setYDirection(-paddle_speed);
        move();
      }
      if (e.getKeyCode() == KeyEvent.VK_DOWN) {
        setYDirection(paddle_speed);
        move();
      }
      break;
    }
  }
  // key releases stop movement
  public void keyReleased(KeyEvent e) {
    switch (paddle_id) {
    case 1:
      if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_S) {
        setYDirection(0); // stop movement
      }
      break;
    case 2:
      if (e.getKeyCode() == KeyEvent.VK_UP ||
          e.getKeyCode() == KeyEvent.VK_DOWN) {
        setYDirection(0); // stop movement
      }
      break;
    }
  }

  public void setYDirection(int yDir) { ySpeed = yDir; }

  public void move() { y += ySpeed; }

  public void draw(Graphics g) {
    if (paddle_id == 1) {
      g.setColor(Color.blue);
    } else {
      g.setColor(Color.red);
    }
    g.fillRect(x, y, width, height);
  }
}
