package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/**
 * Game activity - main game screen where players whack moles
 * Manages game lifecycle and coordinates with GameLogic
 */
public class GameActivity extends AppCompatActivity implements GameLogic.GameCallback {

    // Declare UI elements
    private TextView tvTimer;
    private TextView tvScore;
    private ArrayList<Mole> moles;          // Store all mole objects
    private GameLogic gameLogic;            // Game logic controller

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // Initialize UI elements
        tvTimer = findViewById(R.id.tv_timer_text);
        tvScore = findViewById(R.id.tv_score_text);

        // Initialize moles
        setupMoles();

        // Initialize game logic
        gameLogic = new GameLogic(this, moles, tvScore, tvTimer, this);

        // Start the game
        gameLogic.startGame();
    }

    /**
     * Set up mole objects from ImageViews
     */
    private void setupMoles() {
        moles = new ArrayList<>();

        // Create Mole objects from ImageViews
        moles.add(new Mole(findViewById(R.id.iv_without_mole_01), 0));
        moles.add(new Mole(findViewById(R.id.iv_without_mole_02), 1));
        moles.add(new Mole(findViewById(R.id.iv_without_mole_03), 2));
        moles.add(new Mole(findViewById(R.id.iv_without_mole_04), 3));
        moles.add(new Mole(findViewById(R.id.iv_without_mole_05), 4));
        moles.add(new Mole(findViewById(R.id.iv_without_mole_06), 5));
        moles.add(new Mole(findViewById(R.id.iv_without_mole_07), 6));
        moles.add(new Mole(findViewById(R.id.iv_without_mole_08), 7));
        moles.add(new Mole(findViewById(R.id.iv_without_mole_09), 8));
    }

    @Override
    public void onGameEnd(int finalScore) {
        // Go directly to PlayerActivity when game ends
        Intent intent = new Intent(this, PlayerActivity.class);
        intent.putExtra("playerScore", finalScore);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Stop game when activity is destroyed (avoid memory leaks)
        if (gameLogic != null) {
            gameLogic.stopMoleLoop();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Pause game when activity is paused
        if (gameLogic != null && gameLogic.isGameRunning()) {
            gameLogic.stopMoleLoop();
        }
    }
}