package org.example.repository.Impl;

import org.example.entity.Artist;
import org.example.entity.Track;
import org.example.repository.ArtistRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Repository
public class ArtistRepositoryImpl implements ArtistRepository {

    private List<Artist> artists =  new ArrayList<Artist>();

    @Override
    public void addArtist(Artist artist) {
        artists.add(artist);
        System.out.println(artists.size());


    }

    @Override
    public Artist getArtist(int id) {
        for (Artist artist : artists) {
            if (artist.getId() == id) {
                return artist;
            }
        }
        return null;
    }

    @Override
    public void deleteById(int id) {
        if (getArtist(id) != null) {
            artists.remove(getArtist(id));
        }

    }

    @Override
    public List<Artist> getAllArtists() {
        return artists;
    }

    @Override
    public List<Track> getAllTracksByArtistId(int id) {
        if (getArtist(id) != null) {
            return new ArrayList<>(getArtist(id).getTracks());
        }
        return Collections.emptyList();
    }


}
