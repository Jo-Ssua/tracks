package org.example.repository;

import org.example.entity.Track;

import java.util.List;

public interface TrackRepository {

    void deleteById(int id);

    void addTrack(Track track);

    List<Track> getAllTracks();

    Track getById(int id);





}
