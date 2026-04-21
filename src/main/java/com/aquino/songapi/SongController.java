package com.aquino.songapi;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/songs")
public class SongController {
    private final SongRepository repo;

    public SongController(SongRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Song> getAllSongs() {
        return repo.findAll();
    }

    @PostMapping
    public Song addSong(@RequestBody Song song) {
        return repo.save(song);
    }
}