package org.example.entity;

import java.util.HashSet;
import java.util.Set;

public class Artist {
    private int id;
    private String name;
    private String nationality;

    private Set<Track> tracks =  new HashSet<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public Set<Track> getTracks() {
        return tracks;
    }

    public void setTracks(Set<Track> tracks) {
        this.tracks = tracks;
    }

    public void addTrack(Track track){
        this.tracks.add(track);
        track.getArtists().add(this);
    }

    public void removeTrack(Track track){
        this.tracks.remove(track);
        track.getArtists().remove(this);
    }



}
