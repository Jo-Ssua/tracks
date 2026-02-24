package org.example.service.Impl;

import org.example.entity.Artist;
import org.example.entity.Track;
import org.example.repository.ArtistRepository;
import org.example.repository.Impl.ArtistRepositoryImpl;
import org.example.repository.TrackRepository;
import org.example.service.ArtistService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class ArtistServiceImpl implements ArtistService {

    private ArtistRepository artistRepository;
    private TrackRepository trackRepository;

    public ArtistServiceImpl(ArtistRepository artistRepository, TrackRepository trackRepository) {
        this.artistRepository = artistRepository;
        this.trackRepository = trackRepository;
    }


    @Override
    public void addArtist(Artist artist) {
        artistRepository.addArtist(artist);

    }

    @Override
    public Artist getArtist(int id) {
        return artistRepository.getArtist(id);
    }

    @Override
    public void deleteArtistById(int id) {
        Artist artist = artistRepository.getArtist(id);
        if(artist != null){
            for(Track t : artist.getTracks()){
                trackRepository.deleteById(t.getId());

            }
        }

        artistRepository.deleteById(id);

    }

    @Override
    public List<Artist> getAllArtists() {
        return new ArrayList<Artist>(artistRepository.getAllArtists());
    }

    @Override
    public List<Track> getAllTracksByArtistId(int id) {
        return artistRepository.getAllTracksByArtistId(id);
    }
}
