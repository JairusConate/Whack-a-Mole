package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {

    // Arrays to hold leaderboard slots
    private final ImageView[] ivAvatars = new ImageView[5];
    private final TextView[] tvNames = new TextView[5];
    private final TextView[] tvScores = new TextView[5];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        // Link layout elements (slots 1–5)
        ivAvatars[0] = findViewById(R.id.iv_leaderboard_avatar1);
        tvNames[0] = findViewById(R.id.tv_leaderboard_name1);
        tvScores[0] = findViewById(R.id.tv_leaderboard_score1);

        ivAvatars[1] = findViewById(R.id.iv_leaderboard_avatar2);
        tvNames[1] = findViewById(R.id.tv_leaderboard_name2);
        tvScores[1] = findViewById(R.id.tv_leaderboard_score2);

        ivAvatars[2] = findViewById(R.id.iv_leaderboard_avatar3);
        tvNames[2] = findViewById(R.id.tv_leaderboard_name3);
        tvScores[2] = findViewById(R.id.tv_leaderboard_score3);

        ivAvatars[3] = findViewById(R.id.iv_leaderboard_avatar4);
        tvNames[3] = findViewById(R.id.tv_leaderboard_name4);
        tvScores[3] = findViewById(R.id.tv_leaderboard_score4);

        ivAvatars[4] = findViewById(R.id.iv_leaderboard_avatar5);
        tvNames[4] = findViewById(R.id.tv_leaderboard_name5);
        tvScores[4] = findViewById(R.id.tv_leaderboard_score5);

        // Check if this is a new score submission
        boolean isNewScore = getIntent().getBooleanExtra("newScore", false);
        if (isNewScore) {
            // Get new player data
            String playerName = getIntent().getStringExtra("playerName");
            String avatarColor = getIntent().getStringExtra("avatarColor");
            int playerScore = getIntent().getIntExtra("playerScore", 0);
        }

        // Load leaderboard data (replace with real data later)
        List<Player> topPlayers = Leaderboard.getTopPlayers(5);

        // Display the leaderboard
        showLeaderboard(topPlayers);
    }

    /**
     * Display players in leaderboard slots
     */
    private void showLeaderboard(List<Player> players) {
        for (int i = 0; i < 5; i++) {
            if (i < players.size()) {
                Player p = players.get(i);
                tvNames[i].setText(p.getPlayerName());
                tvScores[i].setText(String.valueOf(p.getPlayerScore()));

                // Use the avatar color if available
                if (p.getAvatarColor() != null) {
                    switch (p.getAvatarColor().toLowerCase()) {
                        case "grey":
                            ivAvatars[i].setImageResource(R.drawable.img_grey_mole);
                            break;
                        case "blue":
                            ivAvatars[i].setImageResource(R.drawable.img_blue_mole);
                            break;
                        case "orange":
                            ivAvatars[i].setImageResource(R.drawable.img_orange_mole);
                            break;
                        case "green":
                            ivAvatars[i].setImageResource(R.drawable.img_green_mole);
                            break;
                        case "purple":
                            ivAvatars[i].setImageResource(R.drawable.img_purple_mole);
                            break;
                        case "pink":
                            ivAvatars[i].setImageResource(R.drawable.img_pink_mole);
                            break;
                        default:
                            ivAvatars[i].setImageResource(R.drawable.img_grey_mole);
                    }
                } else {
                    ivAvatars[i].setImageResource(R.drawable.img_grey_mole);
                }
            } else {
                // Empty slot
                tvNames[i].setText("–");
                tvScores[i].setText("0");
                ivAvatars[i].setImageResource(R.drawable.img_grey_mole);
            }
        }
    }
}