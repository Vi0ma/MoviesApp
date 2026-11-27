package com.example.projet_moviesapp_android;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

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

        RecyclerView RV = findViewById(R.id.RecyclerView);
        RV.setHasFixedSize(true);
        RV.setLayoutManager(new LinearLayoutManager(this));

        MyMovieData[] myMovieData = new MyMovieData[]{
                new MyMovieData("Avengers", "2019", R.drawable.avengers),
                new MyMovieData("Venom", "2018", R.drawable.venom),
                new MyMovieData("Batman Begins", "2005", R.drawable.batman),
                new MyMovieData("Jumanji", "2019", R.drawable.jumanji),
                new MyMovieData("Good Deeds", "2012", R.drawable.good_deeds),
                new MyMovieData("Hulk", "2003", R.drawable.hulk),
                new MyMovieData("Avatar", "2009", R.drawable.avatar),
        };

        MyMovieAdapter MA = new MyMovieAdapter(myMovieData, MainActivity.this);
        RV.setAdapter(MA);
    }
}