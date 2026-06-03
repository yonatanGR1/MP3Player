/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Song;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author yonat
 */
public class SongDAO {
    private ConnectionDB connectionDB;
    private Connection conn;
    
    public SongDAO(){
        connectionDB = new ConnectionDB();
        conn = connectionDB.getConnection();
    }
    
    //INSERTA UNA CANCION TIPO BOOLEAN PARA VER SI SE INGRESO BIEN LOS DATOS 
    public boolean insertSong(Song song){
        String sql = "INSERT INTO songs(title, artist, filepath)"
                     + "VALUES (?, ?, ?)";
        try(
            PreparedStatement ps = conn.prepareStatement(sql)){
            
            ps.setString(1, song.getTitle());
            ps.setString(2, song.getArtist());
            ps.setString(3, song.getFilePath());
            
            //Si no se agrego o inserto la cancion devuelve 0
            return ps.executeUpdate() > 0;
        
        } catch (SQLException e){
            e.printStackTrace();
        }
        
        return false;
    }
    
    //getAllSong
    public List<Song> getAllSong(){
        List<Song> songs = new ArrayList<>();
        
        String sql = "SELECT * FROM songs ORDER BY id";
        
        try(
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            
            while (rs.next()){
                Song song = new Song(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("artist"),
                        rs.getString("filepath")
                );
                
                songs.add(song);
            } 
        } catch(SQLException e){
            e.printStackTrace();
        }
        
        return songs;
        
    }
    
    //BUSCA UNA CANCION ESPECIFICA 
    public Song getSongById(int id){
        String sql = "SELECT * FROM songs WHERE id = ?";
        
        try(
            PreparedStatement ps = conn.prepareStatement(sql)){
            
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                return new Song(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("artist"),
                        rs.getString("filepath")
                );
            }
            
        } catch (SQLException e){
            e.printStackTrace();
        }
        
        return null;
    }
    
    //ELIMINAR CANCION 
    public boolean deleteSong(int id){
        String sql = 
                "DELETE FROM songs WHERE id = ?";
        
        try(
            PreparedStatement ps = conn.prepareStatement(sql)){
        
            ps.setInt(1, id);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e){
            e.printStackTrace();
        }
        
        return false;
    }
    
    //ACTUALIZAR UNA CANCION 
    public boolean updateSong(Song song){
        String sql = 
                "UPDATE songs "
                + "SET title = ?, "
                + "artist = ?, " 
                + "filepath = ? "
                + "WHERE id = ?";
        
        try (
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, song.getTitle());
            ps.setString(2, song.getArtist());
            ps.setString(3, song.getFilePath());
            ps.setInt(4, song.getId());
            
            return ps.executeUpdate() > 0;
        }   catch(SQLException e){
            e.printStackTrace();
        }
        
        return false;
    }
}
