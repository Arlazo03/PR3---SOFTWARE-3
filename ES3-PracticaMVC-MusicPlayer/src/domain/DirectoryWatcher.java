package domain;

import java.nio.file.*;

public class DirectoryWatcher implements Runnable{

    /*DO NOT MAKE ANY CHANGES TO THIS CLASS*/

    private PlayerModelInterface model;
    private Path directory;

    public DirectoryWatcher(Path directoryPath, PlayerModelInterface model){
        this.model = model;
        this.directory = directoryPath;
        Thread thread = new Thread(this);
        thread.start();
    }


    @Override
    public void run() {
        try {
            WatchService watcher = FileSystems.getDefault().newWatchService();

            directory.register(
                    watcher,
                    StandardWatchEventKinds.ENTRY_CREATE,
                    StandardWatchEventKinds.ENTRY_DELETE
            );

            while (true) {
                WatchKey key = watcher.take();

                for (WatchEvent<?> event : key.pollEvents()) {
                    //This method is invoked when the DirectoryWatcher detects a change in the directory
                    model.updateFileList();
                }

                key.reset();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
