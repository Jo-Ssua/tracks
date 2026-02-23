package org.example.repository;

import org.example.entity.Track;

import java.util.ArrayList;
import java.util.List;

public class TrackRepository {

    private List<Track> tracks = new ArrayList<>();

    public void save (Track track) {
        tracks.add(track);
    }

    public Track findById(int id) {
        for (Track track : tracks) {
            if (track.getId() == id) {
                return  track;
            }
        }
        return null;
    }

    public List<Track> findAll() {
        return new ArrayList<>(tracks);
    }

    public void deleteById(int id) {
        tracks.removeIf(track -> track.getId() == id);
    }


}
