import javax.swing.*;
import java.awt.*;

public class SchoolDrawing extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast to Graphics2D for better control
        Graphics2D g2d = (Graphics2D) g;

        // Set anti-aliasing for smoother graphics
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw the school building
        g2d.setColor(new Color(255, 204, 0));
        g2d.fillRect(100, 100, 400, 300);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(100, 100, 400, 300);

        // Draw the roof
        g2d.setColor(new Color(204, 51, 0));
        int[] xPoints = {100, 300, 500};
        int[] yPoints = {100, 50, 100};
        g2d.fillPolygon(xPoints, yPoints, 3);
        g2d.setColor(Color.BLACK);
        g2d.drawPolygon(xPoints, yPoints, 3);

        // Draw windows
        g2d.setColor(Color.WHITE);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                g2d.fillRect(150 + i * 100, 150 + j * 100, 60, 60);
                g2d.setColor(Color.BLACK);
                g2d.drawRect(150 + i * 100, 150 + j * 100, 60, 60);
                g2d.setColor(Color.WHITE);
            }
        }

        // Draw the door
        g2d.setColor(new Color(102, 51, 0));
        g2d.fillRect(270, 300, 60, 100);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(270, 300, 60, 100);

        // Draw the text "SCHOOL"
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 40));
        g2d.drawString("SCHOOL", 200, 270);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("School Drawing");
        SchoolDrawing panel = new SchoolDrawing();

        frame.add(panel);
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
