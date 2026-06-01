package domain;

import javax.sound.sampled.*;
import java.io.File;
import java.nio.file.Path;
import java.util.List;

public class PlayerModel { //TODO: You may need to complete this header

    private Clip currentClip;
    private List<File> availableFiles;
    private Path musicDirectory;

    //TODO: You may add attribues if you need them.



    public PlayerModel(Path musicDirectory) {
        //TODO: Complete
    }

    @Override
    public void playSong(String fileName) {
        //TODO: Ensure only one song/audio clip plays at a time

        try {
            File filePath = new File(musicDirectory + "/" + fileName);
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(filePath);
            currentClip = AudioSystem.getClip();
            currentClip.open(audioInput);
            currentClip.start();
            //At this point, the clip can be played
            //TODO: Use a LineListener to receive notifications when an audio clip stops playing because it's over
        }
        //TODO: Deal with Exceptions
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
    }

}
