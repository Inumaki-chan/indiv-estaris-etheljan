
package com.joysistvi.s20.activity;

import java.sql.*;

public class Main {

    // ==========================================
    // DATABASE CONNECTION
    // ==========================================

    static Connection connect() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/recording_studio_db";
        String username = "root";
        String password = "";

        return DriverManager.getConnection(url, username, password);
    }


    // ==========================================
    // ARTIST METHODS
    // KEEP YOUR EXISTING ARTIST METHODS HERE
    // ==========================================



    // ==========================================
    // PART 1: ALBUM METHODS
    // ==========================================

    // 1. VIEW ALL ALBUMS
    static void viewAllAlbums() {

        String query = "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 0";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n========== ACTIVE ALBUMS ==========");

            boolean hasRecords = false;

            while (rs.next()) {
                hasRecords = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Year: " + rs.getInt("year"));
                System.out.println("Artist: " + rs.getString("artist_name"));
                System.out.println("--------------------------------");
            }

            if (!hasRecords) {
                System.out.println("No active albums found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing albums: " + e.getMessage());
        }
    }


    // 2. CREATE ALBUM
    static void createAlbum(String name, int year, int artistId) {

        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, year);
            pstmt.setInt(3, artistId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Album created successfully!");
                viewAllAlbums();
            } else {
                System.out.println("Failed to create album.");
            }

        } catch (SQLException e) {
            System.out.println("Error creating album: " + e.getMessage());
        }
    }


    // 3. UPDATE ALBUM
    static void updateAlbum(int id, String name, int year, int artistId) {

        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, year);
            pstmt.setInt(3, artistId);
            pstmt.setInt(4, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Album updated successfully!");
                viewAllAlbums();
            } else {
                System.out.println("Album ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error updating album: " + e.getMessage());
        }
    }


    // 4. DELETE ALBUM
    static void deleteAlbum(int id) {

        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Album deleted successfully!");
                viewAllAlbums();
            } else {
                System.out.println("Album ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting album: " + e.getMessage());
        }
    }


    // 5. SEARCH ALBUMS
    static void searchAlbums(String keyword) {

        String query = "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + keyword + "%");

            try (ResultSet rs = pstmt.executeQuery()) {

                System.out.println("\n========== SEARCH ALBUMS ==========");

                boolean hasRecords = false;

                while (rs.next()) {
                    hasRecords = true;

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Year: " + rs.getInt("year"));
                    System.out.println("Artist: " + rs.getString("artist_name"));
                    System.out.println("--------------------------------");
                }

                if (!hasRecords) {
                    System.out.println("No matching albums found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching albums: " + e.getMessage());
        }
    }


    // 6. VIEW ARCHIVED ALBUMS
    static void viewArchivedAlbums() {

        String query = "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n========== ARCHIVED ALBUMS ==========");

            boolean hasRecords = false;

            while (rs.next()) {
                hasRecords = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Year: " + rs.getInt("year"));
                System.out.println("Artist: " + rs.getString("artist_name"));
                System.out.println("--------------------------------");
            }

            if (!hasRecords) {
                System.out.println("No archived albums found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing archived albums: " + e.getMessage());
        }
    }


    // 7. ARCHIVE ALBUM
    static void archiveAlbum(int id) {

        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Album archived successfully!");
                viewAllAlbums();
            } else {
                System.out.println("Album ID not found or already archived.");
            }

        } catch (SQLException e) {
            System.out.println("Error archiving album: " + e.getMessage());
        }
    }


    // 8. RESTORE ALBUM
    static void restoreAlbum(int id) {

        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Album restored successfully!");
                viewAllAlbums();
            } else {
                System.out.println("Album ID not found or already active.");
            }

        } catch (SQLException e) {
            System.out.println("Error restoring album: " + e.getMessage());
        }
    }



    // ==========================================
    // PART 2: SONG METHODS
    // ==========================================

    // 1. VIEW ALL SONGS
    static void viewAllSongs() {

        String query = "SELECT songs.id, songs.title, songs.genre, " +
                "songs.length, songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 0";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n========== ACTIVE SONGS ==========");

            boolean hasRecords = false;

            while (rs.next()) {
                hasRecords = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Genre: " + rs.getString("genre"));
                System.out.println("Length: " + rs.getString("length"));
                System.out.println("Archive Status: " + rs.getInt("is_archived"));
                System.out.println("Album: " + rs.getString("album_name"));
                System.out.println("--------------------------------");
            }

            if (!hasRecords) {
                System.out.println("No active songs found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing songs: " + e.getMessage());
        }
    }


    // 2. CREATE SONG
    static void createSong(String title, String genre, String length, int albumId) {

        String query = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, title);
            pstmt.setString(2, genre);
            pstmt.setString(3, length);
            pstmt.setInt(4, albumId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Song created successfully!");
                viewAllSongs();
            } else {
                System.out.println("Failed to create song.");
            }

        } catch (SQLException e) {
            System.out.println("Error creating song: " + e.getMessage());
        }
    }


    // 3. UPDATE SONG
    static void updateSong(int id, String title, String genre, String length, int albumId) {

        String query = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, title);
            pstmt.setString(2, genre);
            pstmt.setString(3, length);
            pstmt.setInt(4, albumId);
            pstmt.setInt(5, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Song updated successfully!");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error updating song: " + e.getMessage());
        }
    }


    // 4. DELETE SONG
    static void deleteSong(int id) {

        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Song deleted successfully!");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting song: " + e.getMessage());
        }
    }


    // 5. SEARCH SONGS
    static void searchSongs(String keyword) {

        String query = "SELECT songs.id, songs.title, songs.genre, " +
                "songs.length, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + keyword + "%");

            try (ResultSet rs = pstmt.executeQuery()) {

                System.out.println("\n========== SEARCH SONGS ==========");

                boolean hasRecords = false;

                while (rs.next()) {
                    hasRecords = true;

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Title: " + rs.getString("title"));
                    System.out.println("Genre: " + rs.getString("genre"));
                    System.out.println("Length: " + rs.getString("length"));
                    System.out.println("Album: " + rs.getString("album_name"));
                    System.out.println("--------------------------------");
                }

                if (!hasRecords) {
                    System.out.println("No matching songs found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching songs: " + e.getMessage());
        }
    }


    // 6. VIEW ARCHIVED SONGS
    static void viewArchivedSongs() {

        String query = "SELECT songs.id, songs.title, songs.genre, " +
                "songs.length, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n========== ARCHIVED SONGS ==========");

            boolean hasRecords = false;

            while (rs.next()) {
                hasRecords = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Genre: " + rs.getString("genre"));
                System.out.println("Length: " + rs.getString("length"));
                System.out.println("Album: " + rs.getString("album_name"));
                System.out.println("--------------------------------");
            }

            if (!hasRecords) {
                System.out.println("No archived songs found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing archived songs: " + e.getMessage());
        }
    }


    // 7. ARCHIVE SONG
    static void archiveSong(int id) {

        String query = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Song archived successfully!");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found or already archived.");
            }

        } catch (SQLException e) {
            System.out.println("Error archiving song: " + e.getMessage());
        }
    }


    // 8. RESTORE SONG
    static void restoreSong(int id) {

        String query = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Song restored successfully!");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found or already active.");
            }

        } catch (SQLException e) {
            System.out.println("Error restoring song: " + e.getMessage());
        }
    }



    // ==========================================
    // PART 3: TEST METHODS
    // ==========================================

    public static void main(String[] args) {

        viewAllAlbums();
        viewAllSongs();

        viewArchivedAlbums();
        viewArchivedSongs();

        // Uncomment ONE operation at a time.
        // Use IDs that actually exist in your database.

        // searchAlbums("Ben");
        // searchSongs("Harana");

        // archiveAlbum(6);
        // restoreAlbum(6);

        // archiveSong(21);
        // restoreSong(21);

        // createAlbum("Test Album", 2026, 1);
        // updateAlbum(6, "Updated Album", 2026, 1);

        // createSong("Test Song", "Pop", "3:45", 6);
        // updateSong(21, "Updated Song", "Pop", "3:50", 6);

        // deleteSong(21);
        // deleteAlbum(6);
    }
}
