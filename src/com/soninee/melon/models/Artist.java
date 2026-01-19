package com.soninee.melon.models;

public class Artist {
    private final String name;
    private final String profile;

    public Artist(String name, String profile) {
        this.name = name;
        this.profile = profile;
    }

    public String getName() {
        return name;
    }

    public String getProfile() {
        return profile;
    }
}
