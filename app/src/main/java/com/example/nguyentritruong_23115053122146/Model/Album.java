package com.example.nguyentritruong_23115053122146.Model;

import java.io.Serializable;

public class Album implements Serializable {
    private String title;
    private String artist;
    private int imgRe;

    public Album(String title, String artist, int imgRe) {
        this.title = title;
        this.artist = artist;
        this.imgRe = imgRe;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getImgRe() {
        return imgRe;
    }

    public void setImgRe(int imgRe) {
        this.imgRe = imgRe;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }
}
