/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.ia;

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
