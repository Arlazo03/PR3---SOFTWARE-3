package domain;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Observable;
import java.util.stream.Collectors;

public class PlayerModel extends Observable implements PlayerModelInterface {

    private Clip currentClip;
    private List<File> availableFiles;
    private Path musicDirectory;
    private String currentSongName;


    public PlayerModel(Path musicDirectory) {
        this.musicDirectory = musicDirectory;
        this.availableFiles = new ArrayList<>();
        this.currentSongName = "";
        loadFileInfo();
    }

    @Override
    public void playSong(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            return;
        }

        stopSong();

        try {
            File filePath = musicDirectory.resolve(fileName).toFile();
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(filePath);
            currentClip = AudioSystem.getClip();
            Clip clip = currentClip;
            currentClip.open(audioInput);
            currentSongName = fileName;
            currentClip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP
                        && clip == currentClip
                        && clip.getMicrosecondPosition() >= clip.getMicrosecondLength()) {
                    clearCurrentClip();
                    notifyModelChanged();
                }
            });
            currentClip.start();
            notifyModelChanged();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            clearCurrentClip();
            notifyModelChanged();
            e.printStackTrace();
        }
    }

    @Override
    public void stopSong() {
        if (currentClip != null) {
            currentClip.stop();
        }
        clearCurrentClip();
        notifyModelChanged();
    }

    @Override
    public List<String> getFileNameList() {
        return availableFiles.stream()
                .map(File::getName)
                .collect(Collectors.toList());
    }

    @Override
    public void updateFileList() {
        loadFileInfo();
        if (!currentSongName.isEmpty()
                && availableFiles.stream().noneMatch(file -> file.getName().equals(currentSongName))) {
            stopSong();
        } else {
            notifyModelChanged();
        }
    }

    @Override
    public boolean isSongPlaying() {
        return currentClip != null && currentClip.isRunning();
    }

    @Override
    public String getCurrentSongName() {
        return currentSongName;
    }




    /**
     * Creates a list of files containing the .wav files in the directory
     */
    private void loadFileInfo(){
        File dir = musicDirectory.toFile();
        File[] fileList = dir.listFiles();
        assert fileList != null; //We know resources is a directory, if it's not, we have a problem
        availableFiles.clear(); //We start from scratch
        for(File file: fileList){
            String name = file.getName();
            if(file.isFile() && name.toLowerCase().endsWith(".wav")) {
                availableFiles.add(file);
            }
        }
        availableFiles.sort(Comparator.comparing(File::getName));
    }

    private void clearCurrentClip() {
        if (currentClip != null) {
            currentClip.close();
            currentClip = null;
        }
        currentSongName = "";
    }

    private void notifyModelChanged() {
        setChanged();
        notifyObservers();
    }

}
