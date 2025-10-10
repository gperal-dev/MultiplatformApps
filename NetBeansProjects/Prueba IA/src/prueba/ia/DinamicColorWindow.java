/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.ia;

/**
 *
 * @author luisj
 */
// DynamicColorWindow.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class DinamicColorWindow extends JFrame {
    private UserPreferences preferences;
    private AIModel aiModel;
    private JLabel recommendationLabel;

    public DinamicColorWindow(UserPreferences preferences, AIModel aiModel) {
        this.preferences = preferences;
        this.aiModel = aiModel;

        setTitle("Dynamic Color Recommendation");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        recommendationLabel = new JLabel("Move the cursor over the colors to get recommendations");
        recommendationLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel colorPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                for (int y = 0; y < getHeight(); y++) {
                    for (int x = 0; x < getWidth(); x++) {
                        g.setColor(new Color(x * 255 / getWidth(), y * 255 / getHeight(), 128));
                        g.drawRect(x, y, 1, 1);
                    }
                }
            }
        };
        colorPanel.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                Color color = new Color(e.getX() * 255 / colorPanel.getWidth(), e.getY() * 255 / colorPanel.getHeight(), 128);
                String colorHex = String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
                String recommendedWord = aiModel.recommendWord(colorHex);
                recommendationLabel.setText("Recommendation: " + recommendedWord);
            }
        });

        add(colorPanel, BorderLayout.CENTER);
        add(recommendationLabel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
