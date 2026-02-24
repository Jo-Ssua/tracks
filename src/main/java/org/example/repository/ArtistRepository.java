package org.example.repository;

import org.example.entity.Artist;
import org.example.entity.Track;

import java.util.List;

public interface ArtistRepository {

    void addArtist(Artist artist);

    Artist getArtist(int id);

    void deleteById(int id);

    List<Artist> getAllArtists();

    List<Track> getAllTracksByArtistId(int id);


}
