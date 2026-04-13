package com.laxamana.songpractice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Optional;

@Controller
@RequestMapping(path="/laxamana")
public class SongPracticeController {
    @Autowired
    private SongPracticeRepository songPracticeRepository;

    //GET ALL SONGS
    @GetMapping(path="/songs")
    public @ResponseBody Iterable<SongPractice> getAllSongs() {
        return songPracticeRepository.findAll();
    }

    //ADD SONGS
    @PostMapping(path="/songs")
    public ResponseEntity AddSong(@RequestBody SongPractice songpractice) throws URISyntaxException {
        SongPractice savedSong = songPracticeRepository.save(songpractice);
        return ResponseEntity.ok(savedSong);
    }

    //GET SONG BY ID
    @GetMapping(path="songs/{id}")
    public @ResponseBody ResponseEntity<?> getSong(@PathVariable Long id) {
        Optional<SongPractice> song = songPracticeRepository.findById(id);
        if (song.isPresent()) {
            return ResponseEntity.ok(song.get());
        } else {
            return ResponseEntity.badRequest().body("Song with ID " + id + " not found.");
        }
    }

    //DELETE SONG BASE ON ID
    @DeleteMapping(path="songs/{id}")
    public @ResponseBody ResponseEntity<?> deleteSong(@PathVariable Long id) {
        Optional<SongPractice> song = songPracticeRepository.findById(id);
        if (song.isPresent()) {
            songPracticeRepository.deleteById(id);
            return ResponseEntity.ok("Song with ID " + id + " deleted.");
        } else {
            return ResponseEntity.badRequest().body("Song with ID " + id +" not found ");
        }

    }

    //EDIT BASE ON ID
    @PutMapping("songs/{id}")
    public ResponseEntity<?> updateSong(@PathVariable Long id, @RequestBody SongPractice songpractice) {
        try {
            SongPractice currentSong = songPracticeRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Song with ID " + id + " not found."));

            currentSong.setTitle(songpractice.getTitle());
            currentSong.setArtist(songpractice.getArtist());
            currentSong.setAlbum(songpractice.getAlbum());
            currentSong.setGenre(songpractice.getGenre());
            currentSong.setUrl(songpractice.getUrl());

            currentSong = songPracticeRepository.save(currentSong);

            return ResponseEntity.ok(currentSong);

        } catch (RuntimeException e) {
            return ResponseEntity.ok(e.getMessage());
        }
    }

    //GET SONG BASED ON CONDITION

    @GetMapping("songs/search/{key}")
    public ResponseEntity<?> searchSong(@PathVariable String key) {
        Iterable<SongPractice> results = songPracticeRepository
                .findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCaseOrAlbumContainingIgnoreCaseOrGenreContainingIgnoreCase(
                        key, key, key, key);
        if (!results.iterator().hasNext()) {
            return ResponseEntity.ok("[]");
        }
        return ResponseEntity.ok(results);
    }
}
