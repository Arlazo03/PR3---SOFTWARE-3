package domain;

import java.util.List;

public interface PlayerModelInterface{ //TODO: You may need to complete this header

    /*THIS INTERFACE SHOULD NOT NEED MORE METHODS*/

    /**
     * Plays audio file identified by the fileName provided as input parameter.
     * Should ensure that any other audio files being played are stopped before playing a new audio file.
     * @param fileName
     */
    void playSong(String fileName);

    /**
     * Stops the currently playing audio file, if any. Clip should be closed afterwards.
     */
    void stopSong();

    List<String> getFileNameList();

    /**
     * This method should update the file list available in the directory.
     * It is called by the DirectoryWatcher.
     */
    void updateFileList();

    /**
     * Returns true if currently a song is playing, false otherwise
     * @return boolean
     */
    boolean isSongPlaying();

    /**
     * Returns the filename of the song currently being played.
     * If no song is being played, returns an empty String ("")
     * @return fileName String
     */
    String getCurrentSongName();


}
