/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.ia;

/**
 *
 * @author luisj
 */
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
        JButton dynamicColorButton = new JButton("Dynamic Color Recommendation");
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

        dynamicColorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new DinamicColorWindow(preferences, aiModel);
            }
        });

        add(chooseColorButton);
        add(addButton);
        add(dynamicColorButton);
        add(recommendationLabel);

        setVisible(true);
    }
}