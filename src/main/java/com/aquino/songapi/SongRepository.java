package com.aquino.songapi;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SongRepository extends JpaRepository<Song, Long> {
    List<Song> findByTitleContaining(String title);

    List<Song> findByTitleContainingIgnoreCase(String title);

    List<Song> findByArtistContaining(String artist);

    List<Song> findByArtistContainingIgnoreCase(String artist);

    List<Song> findByAlbumContaining(String album);

    List<Song> findByAlbumContainingIgnoreCase(String album);

    List<Song> findByGenreContaining(String genre);

    List<Song> findByGenreContainingIgnoreCase(String genre);

    List<Song> findByTitleOrArtistOrAlbumOrGenre(String title, String artist, String album, String genre);

    List<Song> findByTitleContainingOrArtistContainingOrAlbumOrGenre(String title, String artist, String album, String genre);

    List<Song> findByTitleContainingOrArtistContainingOrAlbumContainingOrGenre(String title, String artist, String album, String genre);

    List<Song> findByTitleContainingOrArtistContainingOrAlbumContainingOrGenreContaining(String title, String artist, String album, String genre);

    List<Song> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCaseOrAlbumIgnoreCaseOrGenreIgnoreCase(String title, String artist, String album, String genre);

    List<Song> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCaseOrAlbumContainingIgnoreCaseOrGenreIgnoreCase(String title, String artist, String album, String genre);

    List<Song> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCaseOrAlbumContainingIgnoreCaseOrGenreContainingIgnoreCase(String title, String artist, String album, String genre);
}