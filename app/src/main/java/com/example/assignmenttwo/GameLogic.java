package com.example.assignmenttwo;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;

/**
 * Core game logic for Whack-a-Mole
 * Handles mole appearance, scoring, and timing
 */
public class GameLogic {
    // Game settings
    private static final long MOLE_DISPLAY_TIME = 1500; // Mole stays up for 1.5 seconds
    private static final long GAME_DURATION = 30000;    // Game lasts 30 seconds

    // Game state variables
    private int currentScore = 0;       // Player's score
    private int timeRemaining = 0;      // Seconds left
    private int currentMoleIndex = -1;  // Index of currently visible mole
    private boolean isGameRunning = false;

    // Game helpers
    private Handler moleHandler;        // Handles mole show/hide timing
    private Runnable moleRunnable;      // Task for showing moles
    private CountDownTimer gameTimer;   // Timer for entire game
    private Random random;              // Random number generator

    // UI references
    private ArrayList<Mole> moles;      // List of all moles
    private TextView scoreTextView;     // Score text
    private TextView timerTextView;     // Timer text
    private Context context;            // App context

    // Callback for game events
    private GameCallback gameCallback;

    // Interface for game events
    public interface GameCallback {
        void onGameEnd(int finalScore);
    }

    // Constructor
    public GameLogic(Context context, ArrayList<Mole> moles,
                     TextView scoreText, TextView timerText, GameCallback callback) {
        this.context = context;
        this.moles = moles;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.gameCallback = callback;
        this.random = new Random();
        this.moleHandler = new Handler();

        // Set up click listeners for all moles
        setupMoleClickListeners();
    }

    /**
     * Set up click listeners for all mole ImageViews
     */
    private void setupMoleClickListeners() {
        for (int i = 0; i < moles.size(); i++) {
            final int moleIndex = i;
            moles.get(i).getImageView().setOnClickListener(v -> {
                onMoleClicked(moleIndex);
            });
        }
    }

    /**
     * Handle mole click
     */
    private void onMoleClicked(int clickedIndex) {
        if (!isGameRunning) return;

        // Check if clicked mole is the currently visible one
        if (clickedIndex == currentMoleIndex && moles.get(clickedIndex).isVisible()) {
            addScore();
            hideMole(); // Hide the mole immediately when hit
        }
    }

    /**
     * Starts a new game.
     */
    public void startGame() {
        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        isGameRunning = true;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    /**
     * Starts countdown timer for the game.
     */
    private void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timerTextView.setText("Time: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                endGame();
            }
        }.start();
    }

    /**
     * Starts mole appearing/disappearing loop.
     */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) return;

                hideMole();  // Hide previous mole
                currentMoleIndex = random.nextInt(moles.size()); // Pick random mole
                showMole(currentMoleIndex); // Show it

                // Schedule next mole appearance
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    /**
     * Stops mole spawning loop.
     */
    public void stopMoleLoop() {
        if (moleHandler != null && moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    /**
     * Show mole at given index.
     */
    private void showMole(int index) {
        if (index >= 0 && index < moles.size()) {
            moles.get(index).setVisible(true);
        }
    }

    /**
     * Hide currently visible mole.
     */
    private void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            moles.get(currentMoleIndex).setVisible(false);
        }
        currentMoleIndex = -1;
    }

    /**
     * Updates the score text on screen.
     */
    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }

    /**
     * Increases player's score when a mole is tapped.
     */
    private void addScore() {
        if (isGameRunning) {
            currentScore++;
            updateScoreText();
        }
    }

    /**
     * End the game
     */
    private void endGame() {
        isGameRunning = false;
        stopMoleLoop();
        hideMole();

        if (gameTimer != null) {
            gameTimer.cancel();
        }

        // Notify callback about game end
        if (gameCallback != null) {
            gameCallback.onGameEnd(currentScore);
        }
    }

    /**
     * Get current score
     */
    public int getCurrentScore() {
        return currentScore;
    }

    /**
     * Check if game is running
     */
    public boolean isGameRunning() {
        return isGameRunning;
    }
}