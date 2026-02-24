package org.example.service.Impl;

import org.example.entity.Artist;
import org.example.entity.Track;
import org.example.repository.ArtistRepository;
import org.example.repository.TrackRepository;
import org.example.service.TrackService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackServiceImpl implements TrackService {

    private TrackRepository trackRepository;
    private ArtistRepository artistRepository;

    public TrackServiceImpl(TrackRepository trackRepository, ArtistRepository artistRepository) {
        this.trackRepository = trackRepository;
        this.artistRepository = artistRepository;
    }

    @Override
    public void deleteTrackById(int id) {

        Track t = trackRepository.getById(id);

        if(t != null){
            for(Artist a : t.getArtists()){
                a.getTracks().remove(t);
            }
        }

        trackRepository.deleteById(id);

    }

    @Override
    public void addTrack(Track track, List<Integer> artistIds) {

        for(Integer id : artistIds){
            Artist a = artistRepository.getArtist(id);
            if(a != null){
                a.addTrack(track);
            }

        }

        trackRepository.addTrack(track);

    }

    @Override
    public List<Track> getAllTracks() {
        return trackRepository.getAllTracks();
    }

    @Override
    public Track getTrackById(int id) {
        return trackRepository.getById(id);
    }
}
