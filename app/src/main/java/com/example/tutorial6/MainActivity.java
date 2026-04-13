package com.example.tutorial6;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ProgressBar progressBar;
    Button btnStart, btnQ1, btnQ2, btnQ3, btnComplete;

    Button btnPlay, btnStop;
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CircleButtonView btnPlus = findViewById(R.id.btnPlus);
        CircleButtonView btnMinus = findViewById(R.id.btnMinus);

        btnPlus.setPlus(true);

        btnMinus.setPlus(false);

        // Mapping
        progressBar = findViewById(R.id.progressBar);
        btnStart = findViewById(R.id.btnStart);
        btnQ1 = findViewById(R.id.btnQ1);
        btnQ2 = findViewById(R.id.btnQ2);
        btnQ3 = findViewById(R.id.btnQ3);
        btnComplete = findViewById(R.id.btnComplete);

        // Set click events
        btnStart.setOnClickListener(v -> progressBar.setProgress(0));

        btnQ1.setOnClickListener(v -> progressBar.setProgress(25));

        btnQ2.setOnClickListener(v -> progressBar.setProgress(50));

        btnQ3.setOnClickListener(v -> progressBar.setProgress(75));

        btnComplete.setOnClickListener(v -> progressBar.setProgress(100));

        btnPlay = findViewById(R.id.btnPlay);
        btnStop = findViewById(R.id.btnStop);

        // Load audio
        mediaPlayer = MediaPlayer.create(this, R.raw.music);

        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!mediaPlayer.isPlaying()) {
                    mediaPlayer.start();
                }
            }
        });

        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                    mediaPlayer.seekTo(0);
                }
            }
        });
    }
}