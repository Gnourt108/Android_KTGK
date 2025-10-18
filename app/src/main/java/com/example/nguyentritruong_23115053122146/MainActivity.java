package com.example.nguyentritruong_23115053122146;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.nguyentritruong_23115053122146.Model.Album;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView lvAlbum;
    Button btnAdd;

    ArrayList<Album> list = new ArrayList<>();

    AlbumAdapter albumAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        lvAlbum = findViewById(R.id.lvAlbum);
        btnAdd = findViewById(R.id.btnAdd);
        albumAdapter = new AlbumAdapter(MainActivity.this, R.layout.list_item, list);
        lvAlbum.setAdapter(albumAdapter);

        list.add(new Album("rosie", "Rose", R.drawable.rosie));
        list.add(new Album("Ruby", "Jennie", R.drawable.ruby));
        list.add(new Album("brat", "Rose", R.drawable.brat));
        list.add(new Album("SOS", "SZA", R.drawable.sos));

        btnAdd.setOnClickListener(v->{

        });


        lvAlbum.setOnItemClickListener((a, v, pos, id) -> {
            Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
            intent.putExtra("albumData", list.get(pos));
            intent.putExtra("index",pos);
            startActivity(intent);
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}