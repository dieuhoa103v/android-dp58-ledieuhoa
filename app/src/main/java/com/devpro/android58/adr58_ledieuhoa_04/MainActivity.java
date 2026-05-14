package com.devpro.android58.adr58_ledieuhoa_04;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView btnMoreLess;
    TextView description;

    boolean isExpanded = false;
    String fullDes = "Aston Hotel, Alice Springs NT 0870, Australia is a modern hotel. elegant 5 star hotel overlooking the sea. perfect for a romantic, charming getaway. The hotel features luxurious rooms with ocean views, a world-class spa, fine dining restaurants, and impeccable service.";

    CheckBox favBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

//        read more_less function
        btnMoreLess = findViewById(R.id.more_less_btn);
        description = findViewById(R.id.description);

        description.setText(fullDes);

        btnMoreLess.setOnClickListener( v -> {
            isExpanded = !isExpanded;
            description.setMaxLines(isExpanded ? Integer.MAX_VALUE : 3);
            btnMoreLess.setText(isExpanded ? "Read Less" : "Read More...");
        });

//        favorite button
        favBtn = findViewById(R.id.favorite);

        favBtn.setOnCheckedChangeListener((compoundButton,isChecked) -> {
            favBtn.setChecked(isChecked);
        });

    }
}