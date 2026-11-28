import java.awt.*;
public class Score extends Rectangle {

  static int G_WIDTH;
  static int G_HEIGHT;
  int player1, player2;

  Score(int G_WIDTH, int G_HEIGHT) {
    Score.G_HEIGHT = G_HEIGHT;
    Score.G_WIDTH = G_WIDTH;
  }

  public void draw(Graphics g) {
    g.setColor(Color.white);
    g.setFont(new Font("Courier", Font.PLAIN, 60));
    g.drawString(String.valueOf(player1), (G_WIDTH / 2) - 85, 50);
    g.drawString(String.valueOf(player2), (G_WIDTH / 2) + 85, 50);
  }
}
