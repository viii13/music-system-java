package com.moodsync.controllers;

import com.moodsync.MainApp;
import com.moodsync.models.Mood;
import com.moodsync.models.UserSession;
import com.moodsync.services.MoodDetectionService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;

public class QuizController {

    @FXML private Label progressLabel;
    @FXML private Label questionLabel;
    @FXML private VBox answersContainer;
    @FXML private ProgressBar progressBar;

    private final MoodDetectionService moodService = new MoodDetectionService();
    private int currentQuestionIndex = 0;
    private final String[] questions = moodService.getQuestions();
    private final String[][] answerTexts = moodService.getAnswerTexts();
    private final Mood[][] answerMoods = moodService.getAnswers();

    @FXML
    public void initialize() {
        showQuestion();
    }

    private void showQuestion() {
        progressLabel.setText("Question " + (currentQuestionIndex + 1) + "/" + questions.length);
        questionLabel.setText(questions[currentQuestionIndex]);
        progressBar.setProgress((double) (currentQuestionIndex + 1) / questions.length);

        answersContainer.getChildren().clear();
        for (int i = 0; i < answerTexts[currentQuestionIndex].length; i++) {
            String text = answerTexts[currentQuestionIndex][i];
            Mood mood = answerMoods[currentQuestionIndex][i];
            
            Button btn = new Button(text);
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setOnAction(e -> handleAnswer(mood));
            answersContainer.getChildren().add(btn);
        }
    }

    private void handleAnswer(Mood mood) {
        moodService.addScore(mood);
        currentQuestionIndex++;

        if (currentQuestionIndex < questions.length) {
            showQuestion();
        } else {
            Mood finalMood = moodService.calculateDominantMood();
            UserSession.getInstance().setCurrentMood(finalMood);
            MainApp.setRoot("dashboard");
        }
    }
}
