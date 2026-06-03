package model;

import static java.awt.PageAttributes.MediaType.C;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import javax.swing.JOptionPane;
import java.lang.String;

/**
 *
 * @author yonat
 */
public class Queue {
    private String FirstSongFilePath; // Ruta del archivo de la primera canción

    // Cola de reproducción de tipo Song
    private Deque<Song> TrackList = new ArrayDeque<>();

    // Método para agregar una canción a la cola
    public void initiallizeSongs(String NombreCancion, String NombreArtista, String filePath) {
        Song Cancion = new Song(NombreCancion, NombreArtista, filePath); // Crear una nueva canción
        TrackList.add(Cancion); // Agregar la canción a la cola
    }

    // Método para obtener la lista de canciones en la cola
    public Deque<Song> getTrackList() {
        return TrackList; // Retornar la cola de canciones
    }

    // Método para obtener la ruta del archivo de la primera canción en la cola
    public String getFirstSongFilePath(int selectedIndexTrackList) {
        // Convertir la cola en una lista temporal y obtener la canción en el índice especificado
        Song firstSong = new ArrayList<>(TrackList).get(selectedIndexTrackList);
        return firstSong.getFilePath(); // Retornar la ruta del archivo de la canción
    }
}
