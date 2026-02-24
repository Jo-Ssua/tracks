package org.example.service;

import org.example.entity.Artist;
import org.example.entity.Track;

import java.util.List;

public interface ArtistService {

    void addArtist(Artist artist);

    Artist getArtist(int id);

    void deleteArtistById(int id);

    List<Artist> getAllArtists();

    List<Track> getAllTracksByArtistId(int id);

}
