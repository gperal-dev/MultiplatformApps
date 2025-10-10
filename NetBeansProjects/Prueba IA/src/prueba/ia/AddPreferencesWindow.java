/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.ia;

/**
 *
 * @author luisj
 */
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
                StringBuilder invalidEntries = new StringBuilder();

                for (String line : lines) {
                    if (line.startsWith("RGB:")) {
                        String[] parts = line.substring(4).trim().split(" ", 2);
                        if (parts.length == 2) {
                            String rgb = parts[0].trim();
                            String word = parts[1].trim();
                            String[] rgbParts = rgb.split(",");

                            if (rgbParts.length == 3) {
                                try {
                                    int r = Integer.parseInt(rgbParts[0].trim());
                                    int g = Integer.parseInt(rgbParts[1].trim());
                                    int b = Integer.parseInt(rgbParts[2].trim());

                                    if (r >= 0 && r <= 255 && g >= 0 && g <= 255 && b >= 0 && b <= 255) {
                                        String colorHex = String.format("#%02x%02x%02x", r, g, b);
                                        preferences.addPreference(colorHex, word);
                                    } else {
                                        invalidEntries.append(line).append("\n");
                                    }
                                } catch (NumberFormatException ex) {
                                    invalidEntries.append(line).append("\n");
                                }
                            } else {
                                invalidEntries.append(line).append("\n");
                            }
                        } else {
                            invalidEntries.append(line).append("\n");
                        }
                    } else {
                        invalidEntries.append(line).append("\n");
                    }
                }

                if (invalidEntries.length() > 0) {
                    JOptionPane.showMessageDialog(null, "Invalid entries:\n" + invalidEntries.toString());
                } else {
                    JOptionPane.showMessageDialog(null, "Preferences added!");
                }
                dispose();
            }
        });

        add(new JScrollPane(inputArea), BorderLayout.CENTER);
        add(addButton, BorderLayout.SOUTH);

        setVisible(true);
    }
}