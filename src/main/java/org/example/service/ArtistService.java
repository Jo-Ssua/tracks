package org.example.service;

import org.example.entity.Artist;
import org.example.repository.ArtistRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ArtistService {

    private ArtistRepository artistRepository;

    //injection
    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public Artist getArtistById(int id) {
        return artistRepository.findById(id);
    }
    public List<Artist> getArtists() {
        return artistRepository.findAll();
    }
    public Artist getArtistByName(String name) {
        return artistRepository.findByName(name);
    }
    public void createArtist(Artist artist) {
        artistRepository.save(artist);
    }
    public void deleteArtistById(int id) {
        artistRepository.deleteById(id);
    }


}
