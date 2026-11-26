import java.awt.*;
import java.util.*;

public class Ball extends Rectangle {
  Random random;
  int xSpeed, ySpeed;
  int initialSpeed = 2;
  Ball(int x, int y, int height, int width) {
    super(x, y, height, width);
    random = new Random();

    // random left or right
    int randXDirection = random.nextInt(2);
    if (randXDirection == 0)
      randXDirection--;
    setXDirection(randXDirection * initialSpeed);

    // random up or down
    int randYDirection = random.nextInt(2);
    if (randYDirection == 0)
      randYDirection--;
    setYDirection(randYDirection * initialSpeed);
  }

  public void setXDirection(int randXDirection) { xSpeed = randXDirection; }

  public void setYDirection(int randYDirection) { ySpeed = randYDirection; }

  // update ball position
  public void move() {
    x += (xSpeed);
    y += (ySpeed);
  }

  public void draw(Graphics g) {
    g.setColor(Color.white);
    g.fillOval(x, y, width, height);
  }
}
