package com.soninee.melon;

import com.soninee.melon.models.Artist;
import com.soninee.melon.models.Song;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MelonService {
    private final List<Song> songs;
    private final List<Artist> artists;

    public MelonService() {
        artists = new ArrayList<>();
        artists.add(new Artist("아이유", "싱어송라이터. 감성적인 발라드부터 팝까지 소화하는 아티스트."));
        artists.add(new Artist("BTS", "글로벌 K-POP 그룹. 메시지와 퍼포먼스가 특징."));
        artists.add(new Artist("뉴진스", "트렌디한 사운드와 감각적인 퍼포먼스를 선보이는 그룹."));

        songs = new ArrayList<>();
        songs.add(new Song(
                "밤편지",
                "아이유",
                "이 밤 그날의 반딧불을 당신의 창 가까이 보낼게요\n사랑을 담아"));
        songs.add(new Song(
                "Spring Day",
                "BTS",
                "보고 싶다 이렇게 말하니까 더 보고 싶다\n너희 사진을 보고 있어도 보고 싶다"));
        songs.add(new Song(
                "Ditto",
                "뉴진스",
                "Stay in the middle like you a little\nDon't want no riddle"));
    }

    public List<Song> searchByLyrics(String keyword) {
        String normalized = keyword.toLowerCase();
        return songs.stream()
                .filter(song -> song.getLyrics().toLowerCase().contains(normalized))
                .collect(Collectors.toList());
    }

    public Optional<Song> findSongByTitle(String title) {
        return songs.stream()
                .filter(song -> song.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    public Optional<Artist> findArtistByName(String name) {
        return artists.stream()
                .filter(artist -> artist.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public List<Song> getAllSongs() {
        return new ArrayList<>(songs);
    }
}
