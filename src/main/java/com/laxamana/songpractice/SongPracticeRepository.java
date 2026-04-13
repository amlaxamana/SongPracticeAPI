package com.laxamana.songpractice;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface SongPracticeRepository extends JpaRepository<SongPractice, Long> {
    List<SongPractice> findByTitleContaining(String title);
    List<SongPractice> findByTitleContainingIgnoreCase(String title);
    List<SongPractice> findByArtistContaining(String title);
    List<SongPractice> findByArtistContainingIgnoreCase(String title);
    List<SongPractice> findByAlbumContaining(String title);
    List<SongPractice> findByAlbumContainingIgnoreCase(String title);
    List<SongPractice> findByGenreContaining(String title);
    List<SongPractice> findByGenreContainingIgnoreCase(String title);
    List<SongPractice> findByTitleOrArtistOrAlbumOrGenre(String title, String artist, String album, String genre);
    List<SongPractice> findByTitleContainingOrArtistContainingOrAlbumOrGenre(String title, String artist, String album, String genre);
    List<SongPractice> findByTitleContainingOrArtistContainingOrAlbumContainingOrGenre(String title, String artist, String album, String genre);
    List<SongPractice> findByTitleContainingOrArtistContainingOrAlbumContainingOrGenreContaining(String title, String artist, String album, String genre);
    List<SongPractice> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCaseOrAlbumIgnoreCaseOrGenreIgnoreCase(String title, String artist, String album, String genre);
    List<SongPractice> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCaseOrAlbumContainingIgnoreCaseOrGenreIgnoreCase(String title, String artist, String album, String genre);
    List<SongPractice> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCaseOrAlbumContainingIgnoreCaseOrGenreContainingIgnoreCase(String title, String artist, String album, String genre);
}
