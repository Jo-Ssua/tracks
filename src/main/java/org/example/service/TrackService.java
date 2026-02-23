package org.example.service;

import org.example.entity.Artist;
import org.example.entity.Track;
import org.example.repository.ArtistRepository;
import org.example.repository.TrackRepository;

import java.util.List;

public class TrackService {

    private TrackRepository trackRepository;
    private ArtistRepository artistRepository;

    //injection
    public TrackService(TrackRepository trackRepository,  ArtistRepository artistRepository) {
        this.trackRepository = trackRepository;
        this.artistRepository = artistRepository;
    }

    public List<Track> getTracks() {
        return trackRepository.findAll();
    }


    public void deleteById(int id) {

        Track track = trackRepository.findById(id);

        if (track != null) {
            for(Artist artist : track.getArtists()) {
                artist.getTracks().remove(track);
            }
        }

        trackRepository.deleteById(id);
    }

    public Track getTrackById(int id) {
        return trackRepository.findById(id);
    }
    public void createTrack(Track track, List<Integer> artistIds) {
        for (Integer artistId : artistIds) {
            Artist artist = artistRepository.findById(artistId);
            if(artist != null){
                artist.addTrack(track);
            }
        }


        trackRepository.save(track);
    }

}
