package org.example.repository;

import org.example.entity.Artist;

import java.util.ArrayList;
import java.util.List;

public class ArtistRepository {

    private List<Artist> artists = new ArrayList<>();

    public void save(Artist artist) {
        artists.add(artist);
    }

    public Artist findById(int id) {
        for (Artist artist : artists) {
            if (artist.getId() == id) {
                return artist;
            }
        }
        return null;
    }

    public List<Artist> findAll() {
        return new ArrayList<>(artists);
    }

    public Artist findByName(String name) {
        for (Artist artist : artists) {
            if (artist.getName().equals(name)) {
                return artist;
            }
        }
        return null;
    }

    public void deleteById(int id) {
        artists.removeIf(artist -> artist.getId() == id);
    }

}
