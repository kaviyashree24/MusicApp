package com.example.musicapp;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    SongAdapter adapter;
    List<Song> songList;

    Button btnAll, btnMelody, btnRock;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnAll = findViewById(R.id.btnAll);
        btnMelody = findViewById(R.id.btnMelody);
        btnRock = findViewById(R.id.btnRock);

        songList = new ArrayList<>();

        songList.add(new Song("Peace Melody", "Melody", R.raw.song1));
        songList.add(new Song("Rock Beat", "Rock", R.raw.song2));

        adapter = new SongAdapter(songList, this);
        recyclerView.setAdapter(adapter);

        btnAll.setOnClickListener(v -> adapter.updateList(songList));

        btnMelody.setOnClickListener(v ->
                filterCategory("Melody"));

        btnRock.setOnClickListener(v ->
                filterCategory("Rock"));
    }

    private void filterCategory(String category) {

        List<Song> filteredList = new ArrayList<>();

        for (Song song : songList) {
            if (song.getCategory().equals(category)) {
                filteredList.add(song);
            }
        }

        adapter.updateList(filteredList);
    }
}
