package org.example.service;

import org.example.entity.Track;

import java.util.List;

public interface TrackService {

    void deleteTrackById(int id);

    void addTrack(Track track, List<Integer> artistIds);

    List<Track> getAllTracks();

    Track getTrackById(int id);


}
