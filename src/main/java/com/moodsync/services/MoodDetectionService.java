package com.moodsync.services;

import com.moodsync.models.Mood;
import java.util.HashMap;
import java.util.Map;

public class MoodDetectionService {
    private final Map<Mood, Integer> scores = new HashMap<>();

    public MoodDetectionService() {
        reset();
    }

    public void reset() {
        scores.put(Mood.HAPPY, 0);
        scores.put(Mood.CALM, 0);
        scores.put(Mood.SAD, 0);
    }

    public void addScore(Mood mood) {
        scores.put(mood, scores.get(mood) + 1);
    }

    public Mood calculateDominantMood() {
        return scores.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(Mood.CALM);
    }

    public String[] getQuestions() {
        return new String[]{
                "How would you describe the lighting in your ideal room right now?",
                "Which environment feels more inviting today?",
                "What kind of activity are you gravitating towards?",
                "If you could pick a color for your current energy, what would it be?",
                "How do you feel about the pace of your day so far?"
        };
    }

    public Mood[][] getAnswers() {
        return new Mood[][]{
                {Mood.HAPPY, Mood.CALM, Mood.SAD}, // Bright, Soft, Dim
                {Mood.HAPPY, Mood.CALM, Mood.SAD}, // Garden, Library, Rainy Window
                {Mood.HAPPY, Mood.CALM, Mood.SAD}, // Dancing, Reading, Thinking
                {Mood.HAPPY, Mood.CALM, Mood.SAD}, // Yellow, Blue, Grey
                {Mood.HAPPY, Mood.CALM, Mood.SAD}  // Energetic, Peaceful, Slow
        };
    }

    public String[][] getAnswerTexts() {
        return new String[][]{
                {"Bright and Sunlight", "Soft and Cozy", "Dim and Moody"},
                {"Sunlit Park", "Quiet Library", "A Rainy Window"},
                {"Dancing / Socializing", "Quiet Reading", "Introspection"},
                {"Vibrant Yellow", "Peaceful Blue", "Muted Grey"},
                {"Energetic and Fast", "Steady and Balanced", "Slow and Pensive"}
        };
    }
}
