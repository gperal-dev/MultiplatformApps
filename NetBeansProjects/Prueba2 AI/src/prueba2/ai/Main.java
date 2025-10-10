/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba2.ai;

/**
 *
 * @author luisj
 */
// Main.java
import java.util.HashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UserPreferences preferences = new UserPreferences();
            AIModel aiModel = new AIModel(preferences);
            new ColorChooserGUI(preferences, aiModel);
        });
    }
}


public class UserPreferences {
    private Map<String, String> colorToWordMap;

    public UserPreferences() {
        colorToWordMap = new HashMap<>();
    }

    public void addPreference(String color, String word) {
        colorToWordMap.put(color, word);
    }

    public String getWordForColor(String color) {
        return colorToWordMap.getOrDefault(color, "No word found");
    }

    public Map<String, String> getPreferences() {
        return colorToWordMap;
    }
}

// AIModel.java
import java.awt.Color;
import java.util.Map;

public class AIModel {
    private UserPreferences preferences;

    public AIModel(UserPreferences preferences) {
        this.preferences = preferences;
    }

    public String recommendWord(String colorHex) {
        Color targetColor = Color.decode(colorHex);
        double minDistance = Double.MAX_VALUE;
        String closestWord = "No word found";

        for (Map.Entry<String, String> entry : preferences.getPreferences().entrySet()) {
            Color storedColor = Color.decode(entry.getKey());
            double distance = colorDistance(targetColor, storedColor);
            if (distance < minDistance) {
                minDistance = distance;
                closestWord = entry.getValue();
            }
        }
        return closestWord;
    }

    private double colorDistance(Color c1, Color c2) {
        int rDiff = c1.getRed() - c2.getRed();
        int gDiff = c1.getGreen() - c2.getGreen();
        int bDiff = c1.getBlue() - c2.getBlue();
        return Math.sqrt(rDiff * rDiff + gDiff * gDiff + bDiff * bDiff);
    }
}

// ColorChooserGUI.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ColorChooserGUI extends JFrame {
    private UserPreferences preferences;
    private AIModel aiModel;

    public ColorChooserGUI(UserPreferences preferences, AIModel aiModel) {
        this.preferences = preferences;
        this.aiModel = aiModel;

        setTitle("Color Chooser");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton chooseColorButton = new JButton("Choose Color");
        JButton addButton = new JButton("Add Preference");
        JLabel recommendationLabel = new JLabel("Recommendation: ");

        chooseColorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Color color = JColorChooser.showDialog(null, "Choose a color", Color.white);
                if (color != null) {
                    String colorHex = String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
                    String recommendedWord = aiModel.recommendWord(colorHex);
                    recommendationLabel.setText("Recommendation: " + recommendedWord);
                }
            }
        });

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddPreferencesWindow(preferences);
            }
        });

        add(chooseColorButton);
        add(addButton);
        add(recommendationLabel);

        setVisible(true);
    }
}

// AddPreferencesWindow.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddPreferencesWindow extends JFrame {
    private UserPreferences preferences;

    public AddPreferencesWindow(UserPreferences preferences) {
        this.preferences = preferences;

        setTitle("Add Multiple Preferences");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JTextArea inputArea = new JTextArea();
        JButton addButton = new JButton("Add Preferences");

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String[] lines = inputArea.getText().split("\n");
                for (String line : lines) {
                    String[] parts = line.split(" ");
                    if (parts.length == 2) {
                        String rgb = parts[0].replace("RGB:", "").trim();
                        String word = parts[1].trim();
                        String[] rgbParts = rgb.split(",");
                        if (rgbParts.length == 3) {
                            try {
                                int r = Integer.parseInt(rgbParts[0]);
                                int g = Integer.parseInt(rgbParts[1]);
                                int b = Integer.parseInt(rgbParts[2]);
                                String colorHex = String.format("#%02x%02x%02x", r, g, b);
                                preferences.addPreference(colorHex, word);
                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(null, "Invalid RGB format: " + rgb);
                            }
                        }
                    }
                }
                JOptionPane.showMessageDialog(null, "Preferences added!");
                dispose();
            }
        });

        add(new JScrollPane(inputArea), BorderLayout.CENTER);
        add(addButton, BorderLayout.SOUTH);

        setVisible(true);
    }
}

