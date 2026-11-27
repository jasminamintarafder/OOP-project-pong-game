import java.awt.*;
import javax.swing.*;

public class GameFrame extends JFrame {
  GamePanel panel; // The panel where game is drawn

  GameFrame() {
    panel = new GamePanel();
    this.add(panel);
    this.setTitle("Pong Game");
    this.setResizable(false);
    this.setBackground(Color.BLACK);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.pack(); // Size frame to fit preferred size of components
    this.setVisible(true);
    this.setLocationRelativeTo(null);
  }
}