/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.SongDAO;
import model.Song;

import java.util.List;
/**
 *
 * @author yonat
 */
public class SongController {
    private SongDAO dao;
    
    public SongController(){
        dao = new SongDAO();
    }
    
    public boolean guardarCancion(String titulo, String artista, String ruta){
        Song song = new Song(titulo, artista , ruta);
        
        return dao.insertSong(song);
    }
    
    public List<Song> obtenerCanciones(){
        return dao.getAllSong();
    }
    
    public Song buscarCancion(int id){
        return dao.getSongById((id));
    }
    
    public boolean eliminarCancion(int id){
        return dao.deleteSong(id);
    }
    
    public boolean actualizarCancion(Song song){
        return dao.updateSong(song);
    }
}
