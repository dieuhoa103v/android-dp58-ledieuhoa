package com.devpro.android58.adr58_ledieuhoa_05;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.devpro.android58.adr58_ledieuhoa_05.adapter.ImageAdapter;
import com.devpro.android58.adr58_ledieuhoa_05.model.ImageItem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;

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

        recyclerView = findViewById(R.id.recycle_view);

        ImageItem[] images = {
                new ImageItem(R.drawable.red_forest), new ImageItem(R.drawable.earth), new ImageItem(R.drawable.rubik),
                new ImageItem(R.drawable.cave), new ImageItem(R.drawable.e_panda), new ImageItem(R.drawable.love),
                new ImageItem(R.drawable.night), new ImageItem(R.drawable.golden_cat), new ImageItem(R.drawable.golden_fish),
                new ImageItem(R.drawable.afternoon), new ImageItem(R.drawable.black_lion), new ImageItem(R.drawable.city_night),
                new ImageItem(R.drawable.art), new ImageItem(R.drawable.mahadev), new ImageItem(R.drawable.afternoon),
                new ImageItem(R.drawable.purple_pink_street), new ImageItem(R.drawable.black_white_city), new ImageItem(R.drawable.foggy_trees),
                new ImageItem(R.drawable.aesthetic), new ImageItem(R.drawable.eyes), new ImageItem(R.drawable.sunset_city),
                new ImageItem(R.drawable.china)
        };

        ArrayList<ImageItem> imageList = new ArrayList<>(Arrays.asList(images));

        ImageAdapter adapter = new ImageAdapter(imageList, R.layout.image_item);
        adapter.setOnClickListener((position, view) -> {
            ImageItem image = imageList.get(position);
            Toast.makeText(this, image.toString(), Toast.LENGTH_SHORT).show();
        } );

        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, LinearLayoutManager.VERTICAL));

    }

}