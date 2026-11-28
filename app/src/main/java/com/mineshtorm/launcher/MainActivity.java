package com.mineshtorm.launcher;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView status = findViewById(R.id.status);
        ProgressBar progress = findViewById(R.id.progress);
        Button play = findViewById(R.id.play);
        play.setOnClickListener(v -> {
            play.setEnabled(false);
            status.setText("Launching...");
            GameLauncher.launch(new GameLauncher.Callback() {
                public void onProgress(int value, String message) { progress.setProgress(value); status.setText(message); }
                public void onDone(boolean success) { play.setEnabled(true); status.setText(success ? "Minecraft launch requested" : "Launch failed"); }
            });
        });
        findViewById(R.id.msButton).setOnClickListener(v -> getSupportFragmentManager().beginTransaction().replace(R.id.content, new VisualsFragment()).addToBackStack(null).commit());
    }
}
