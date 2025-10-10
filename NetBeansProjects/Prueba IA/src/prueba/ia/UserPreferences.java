/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.ia;

// UserPreferences.java
import java.util.HashMap;
import java.util.Map;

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
