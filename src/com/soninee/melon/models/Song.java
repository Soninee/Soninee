package com.soninee.melon.models;

public class Song {
    private final String title;
    private final String artistName;
    private final String lyrics;

    public Song(String title, String artistName, String lyrics) {
        this.title = title;
        this.artistName = artistName;
        this.lyrics = lyrics;
    }

    public String getTitle() {
        return title;
    }

    public String getArtistName() {
        return artistName;
    }

    public String getLyrics() {
        return lyrics;
    }
}
