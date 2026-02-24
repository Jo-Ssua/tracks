package org.example.repository.Impl;

import org.example.entity.Track;
import org.example.repository.TrackRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TrackRepositoryImpl implements TrackRepository {

    private List<Track> tracks = new ArrayList<Track>();

    @Override
    public void deleteById(int id) {
        if(getById(id) != null){
            tracks.remove(getById(id));
        }

    }

    @Override
    public void addTrack(Track track) {
        tracks.add(track);

    }

    @Override
    public List<Track> getAllTracks() {
        return tracks;
    }

    @Override
    public Track getById(int id) {
        for (Track track : tracks) {
            if (track.getId() == id) {
                return track;
            }
        }
        return null;
    }
}
