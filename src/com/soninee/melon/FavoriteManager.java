package com.soninee.melon;

import com.soninee.melon.models.Song;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class FavoriteManager {
    private final Set<Song> favorites = new LinkedHashSet<>();

    public void addFavorite(Song song) {
        favorites.add(song);
    }

    public List<Song> getFavorites() {
        return new ArrayList<>(favorites);
    }

    public boolean isEmpty() {
        return favorites.isEmpty();
    }
}
