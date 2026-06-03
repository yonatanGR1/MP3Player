package service;

import model.*;
import model.Queue;
import view.MP3;
import java.io.File;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JOptionPane;

/**
 *
 * @author yonat
 */
public class Player {
    private Queue queue;          // Cola de reproducción que almacena las canciones
    private MP3 mp3;              // Referencia a un objeto MP3 para actualizar información
    private Clip clip;            // Objeto Clip para manejar la reproducción de audio
    private boolean isPaused = false; // Indica si la reproducción está en pausa
    private long pausePosition = 0;   // Posición en microsegundos donde se pausó la canción
    private boolean nextCalled = false; // Indica si se ha llamado al método next

    // Constructor que inicializa el reproductor con una cola de reproducción y un objeto MP3
    public Player(Queue queue, MP3 mp3) {
        this.queue = queue;
        this.mp3 = mp3;
    }

    // Método para cargar y reproducir una canción, dada su posición en la cola
    public void cargarCancion(int selectedIndexCancion) {
        playSong(selectedIndexCancion); // Configurar la reproducción de la canción
        startSong(); // Iniciar la reproducción
    }

    // Método privado para configurar la reproducción de una canción, dada su posición en la cola
    private void playSong(int songIndex) {
        if(clip != null){clip.stop(); clip.close();}
        String route = queue.getFirstSongFilePath(songIndex); // Obtener la ruta del archivo de la canción
        File audioFile = new File(route);
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile); // Crear flujo de audio
            clip = AudioSystem.getClip(); // Obtener un Clip para reproducir el audio
            clip.addLineListener(event -> {
                // Escuchar eventos del Clip para manejar el fin de la reproducción
                if (event.getType() == LineEvent.Type.STOP && !isPaused && !nextCalled) {
                    nextAutomatic(); // Pasar a la siguiente canción automáticamente
                    mp3.updateName(); // Actualizar el nombre de la canción en el objeto MP3
                }
            });
            clip.open(audioStream); // Abrir el flujo de audio en el Clip
        } catch (Exception ex) {
            ex.printStackTrace(); // Manejar errores en caso de fallo al cargar el archivo de audio
        }
    }

    // Método privado para iniciar la reproducción de la canción cargada
    private void startSong() {
        if (clip != null) {
            clip.start(); // Iniciar la reproducción
        } else {
            System.out.println("Error: no se pudo iniciar la canción."); // Error si no hay canción cargada
        }
    }

    // Método privado para pasar automáticamente a la siguiente canción en la cola
    private void nextAutomatic() {
        if (!queue.getTrackList().isEmpty()) { // Verificar si la cola no está vacía
            if (clip.isRunning()) {
                clip.close(); // Cerrar la canción actual si está reproduciendo
            }
            queue.getTrackList().removeFirst(); // Remover la canción actual de la cola
            if (!queue.getTrackList().isEmpty()) {
                playSong(0); // Reproducir la siguiente canción en la cola
                startSong(); // Iniciar la reproducción
            } else {
                System.out.println("No hay más canciones en la cola."); // Mensaje si no hay más canciones
            }
        } else {
            System.out.println("La cola de reproducción está vacía."); // Mensaje si la cola está vacía
        }
    }

    // Método público para pasar manualmente a la siguiente canción en la cola
    public void next() {
        if (!queue.getTrackList().isEmpty()) { // Verificar si la cola no está vacía
            nextCalled = true;
            clip.close(); // Cerrar la canción actual
            queue.getTrackList().removeFirst(); // Remover la canción actual de la cola
            if (!queue.getTrackList().isEmpty()) {
                playSong(0); // Reproducir la siguiente canción en la cola
                startSong(); // Iniciar la reproducción
            } else {
                System.out.println("No hay más canciones en la cola."); // Mensaje si no hay más canciones
            }
            nextCalled = false;
        } else {
            System.out.println("La cola de reproducción está vacía"); // Mensaje si la cola está vacía
        }
    }

    // Método público para pausar la reproducción
    public void pause() {
        if (clip != null && clip.isRunning()) {
            pausePosition = clip.getMicrosecondPosition(); // Guardar la posición de pausa
            isPaused = true;
            clip.stop(); // Detener la reproducción
        }
    }

    // Método público para reanudar la reproducción desde la posición de pausa
    public void resume() {
        if (clip != null && isPaused) {
            clip.setMicrosecondPosition(pausePosition); // Establecer la posición desde donde reanudar
            isPaused = false;
            clip.start(); // Reanudar la reproducción
        }
    }

    // Método público para cerrar la reproducción actual
    public void closeSong() {
        if (clip != null) {
            clip.close(); // Cerrar el Clip de audio
        }
    }
}