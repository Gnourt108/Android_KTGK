package com.example.nguyentritruong_23115053122146;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.nguyentritruong_23115053122146.Model.Album;

public class DetailsActivity extends AppCompatActivity {
    EditText edtTitle, edtArtist;

    ImageView avatarDetail;

    Button btnReturn;
    int index;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_details);

        edtArtist = findViewById(R.id.edtArtist);
        edtTitle = findViewById(R.id.edtTitle);
        avatarDetail = findViewById(R.id.avatarDetails);
        btnReturn = findViewById(R.id.btnReturn);

        btnReturn.setOnClickListener( v -> {
            Intent intent = new Intent(DetailsActivity.this, MainActivity.class);
            startActivity(intent);
        });

        Album album = (Album) getIntent().getSerializableExtra("albumData");
        index = getIntent().getIntExtra("index", -1);
        edtTitle.setText(album.getTitle());
        edtArtist.setText(album.getArtist());
        avatarDetail.setImageResource(album.getImgRe());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}