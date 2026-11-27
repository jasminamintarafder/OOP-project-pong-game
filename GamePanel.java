
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GamePanel extends JPanel implements Runnable {
  // game dimension
  static final int G_WIDTH = 1000;
  static final int G_HEIGHT = (int)(G_WIDTH * (0.5555));
  // game object dimension
  static final int BALL_SIZE = 20;
  static final int PADDLE_WIDTH = 25;
  static final int PADDLE_HEIGHT = 100;

  static final Dimension SCREEN_SIZE = new Dimension(G_WIDTH, G_HEIGHT);

  Thread gameThread;
  Image img;
  Graphics graphics;
  Paddle paddle1, paddle2;
  Ball ball;
  Score score;

  GamePanel() {
    newPaddle();
    newBall();

    score = new Score(G_WIDTH, G_HEIGHT);
    this.setFocusable(true);
    this.addKeyListener(new AL());
    this.setPreferredSize(SCREEN_SIZE);

    gameThread = new Thread(this);
    gameThread.start();
  }
  public void newBall() {
    // center ball position
    ball = new Ball((G_WIDTH / 2) - (BALL_SIZE / 2),
                    (G_HEIGHT / 2) - (BALL_SIZE / 2), BALL_SIZE, BALL_SIZE);
  }

  public void newPaddle() {
    // left paddle
    paddle1 = new Paddle(0, (G_HEIGHT / 2) - (PADDLE_HEIGHT / 2), PADDLE_WIDTH,
                         PADDLE_HEIGHT, 1);
    // right paddle
    paddle2 =
        new Paddle(G_WIDTH - PADDLE_WIDTH, (G_HEIGHT / 2) - (PADDLE_HEIGHT / 2),
                   PADDLE_WIDTH, PADDLE_HEIGHT, 2);
  }

  public void paint(Graphics g) {
    // double buffering setup
    img = createImage(getWidth(), getHeight());
    graphics = img.getGraphics();
    draw(graphics);               // draw game to buffer
    g.drawImage(img, 0, 0, this); // draw buffer to screen
  }

  public void draw(Graphics g) {
    paddle1.draw(g);
    paddle2.draw(g);
    ball.draw(g);
    score.draw(g);
  }
  public void move() {
    paddle1.move();
    paddle2.move();
    ball.move();
  }

  public void checkCollision() {

    // peddles & window
    if (paddle1.y <= 0)
      paddle1.y = 0;
    if (paddle1.y >= (G_HEIGHT - PADDLE_HEIGHT))
      paddle1.y = (G_HEIGHT - PADDLE_HEIGHT);
    if (paddle2.y <= 0)
      paddle2.y = 0;
    if (paddle2.y >= (G_HEIGHT - PADDLE_HEIGHT))
      paddle2.y = (G_HEIGHT - PADDLE_HEIGHT);

    // ball & window
    if (ball.y <= 0)
      ball.setYDirection(-ball.ySpeed);
    if (ball.y >= (G_HEIGHT - BALL_SIZE))
      ball.setYDirection(-ball.ySpeed);

    // ball & paddle
    if (ball.intersects(paddle1)) {
      ball.xSpeed *= -1;
      ball.xSpeed++;
      if (ball.ySpeed > 0)
        ball.ySpeed++;
      else
        ball.ySpeed--;
      ball.setXDirection(ball.xSpeed);
      ball.setYDirection(ball.ySpeed);
    }

    if (ball.intersects(paddle2)) {
      ball.xSpeed *= -1;
      ball.xSpeed++;
      if (ball.ySpeed > 0)
        ball.ySpeed++;
      else
        ball.ySpeed--;
      ball.setXDirection(-ball.xSpeed);
      ball.setYDirection(ball.ySpeed);
    }

    // bal out of play and scoring
    if (ball.x <= 0) {
      score.player2++;
      // reset ball and paddle
      newPaddle();
      newBall();
    }
    if (ball.x >= G_WIDTH - BALL_SIZE) {
      score.player1++;
      // reset ball and paddle
      newPaddle();
      newBall();
    }
  }

  public void run() {
    // 60 fps implementation
    long lastTime = System.nanoTime();
    double amountOfTicks = 60.0;
    double nanoSeconds = 1000000000 / amountOfTicks;
    double delta = 0;

    // game loop
    while (true) {
      long now = System.nanoTime();
      delta += (now - lastTime) / nanoSeconds;
      lastTime = now;
      if (delta >= 1) {
        move();
        checkCollision();
        repaint();
        delta--;
      }
    }
  }
  // keyboard input handling
  public class AL extends KeyAdapter {

    public void keyPressed(KeyEvent e) {
      paddle1.keyPressed(e);
      paddle2.keyPressed(e);
    }

    public void keyReleased(KeyEvent e) {
      paddle1.keyReleased(e);
      paddle2.keyReleased(e);
    }
  }
}
