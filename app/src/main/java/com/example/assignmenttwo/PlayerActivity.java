package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class PlayerActivity extends AppCompatActivity {

    // UI Components
    private EditText etPlayerName;
    private RadioGroup rgAvatar;
    private TextView tvPlayerScore;

    private int playerScore = 0; // default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        // Link UI elements
        etPlayerName = findViewById(R.id.et_playername);
        rgAvatar = findViewById(R.id.rg_avatar);
        tvPlayerScore = findViewById(R.id.tv_playerscore);

        // Get score passed from GameActivity
        playerScore = getIntent().getIntExtra("playerScore", 0);

        // Set score text with the actual game score
        tvPlayerScore.setText("Score: " + playerScore);

        // Handle back button press using OnBackPressedDispatcher
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Go back to MainActivity instead of GameActivity
                Intent intent = new Intent(PlayerActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });
    }

    /**
     * Called when the Submit button is clicked.
     * Defined in XML using android:onClick="onClickSubmit"
     */
    public void onClickSubmit(View view) {
        // Get player name
        String playerName = etPlayerName.getText().toString().trim();

        // Validate player name
        if (playerName.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get selected avatar color
        int selectedId = rgAvatar.getCheckedRadioButtonId();
        String avatarColor;
        if (selectedId != -1) {
            RadioButton selectedRadio = findViewById(selectedId);
            avatarColor = selectedRadio.getText().toString().toLowerCase();
        } else {
            Toast.makeText(this, "Please select an avatar color", Toast.LENGTH_SHORT).show();
            return;
        }

        // Show confirmation (optional)
        String message = "Name: " + playerName + "\n" +
                "Avatar: " + avatarColor + "\n" +
                "Score: " + playerScore;
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

        // Save player data and go to leaderboard
        savePlayerAndGoToLeaderboard(playerName, avatarColor, playerScore);
    }

    /**
     * Save player data and navigate to leaderboard
     */
    private void savePlayerAndGoToLeaderboard(String playerName, String avatarColor, int score) {
        // Create a new Player object and add it to the leaderboard
        Player newPlayer = new Player(playerName, avatarColor, score);
        Leaderboard.addPlayer(newPlayer);

        // Go to leaderboard to show updated results
        Intent intent = new Intent(this, LeaderboardActivity.class);
        intent.putExtra("newScore", true); // Flag to show this is a new submission

        startActivity(intent);
        finish(); // Close this activity
    }
}