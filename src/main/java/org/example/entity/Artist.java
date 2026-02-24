package org.example.entity;


import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Artist {

    private int id;
    private String name;
    private String nationality;
    private Set<Track> tracks = new HashSet<Track>();

    public Artist(int id, String name, String nationality) {
        this.id = id;
        this.name = name;
        this.nationality = nationality;
    }

    public Artist() {}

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

    public void setTracks(Set<Track> tracks) {
        this.tracks = tracks;
    }

    public Set<Track> getTracks() {
        return tracks;
    }

    public void addTrack(Track track) {
        tracks.add(track);
        track.getArtists().add(this);

    }

    public void removeTrack(Track track) {
        tracks.remove(track);
        track.getArtists().remove(this);
    }

}
