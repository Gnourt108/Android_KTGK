package com.example.nguyentritruong_23115053122146;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.nguyentritruong_23115053122146.Model.Album;

import java.util.ArrayList;
import java.util.List;

public class AlbumAdapter extends ArrayAdapter<Album> {

    public AlbumAdapter(@NonNull Context context, int resource, @NonNull List<Album> objects) {
        super(context, resource, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if(convertView == null){
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item, parent, false);
        }
        ImageView avatar = convertView.findViewById(R.id.avatar);
        TextView txtTitle = convertView.findViewById(R.id.txtTitle);
        TextView txtArtist = convertView.findViewById(R.id.txtAritist);

        Album album = getItem(position);
        avatar.setImageResource(album.getImgRe());
        txtTitle.setText(album.getTitle());
        txtArtist.setText(album.getArtist());

        return convertView;
    }
}
