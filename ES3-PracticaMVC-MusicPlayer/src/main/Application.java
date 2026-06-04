package main;

import controller.PlayerController;
import controller.PlayerControllerInterface;
import domain.DirectoryWatcher;
import domain.PlayerModel;
import domain.PlayerModelInterface;
import view.DropdownPlayerView;
import view.ListPlayerView;
import view.PlayerViewInterface;
import view.ViewType;

import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;

public class Application {

    private Path directoryPath;
    private PlayerModelInterface model;
    private PlayerViewInterface view;
    private DirectoryWatcher watcher;
    private PlayerControllerInterface controller;
    private ViewType currentViewType;

    public Application(){
        directoryPath = resolveMusicDirectory();
        model = new PlayerModel(directoryPath);
        view = new DropdownPlayerView(model);
        currentViewType = ViewType.DROPDOWN;
        watcher = new DirectoryWatcher(directoryPath,model);

        controller = new PlayerController(model, view, this);
        view.setController(controller);

        view.setVisible(true);
    }

    /**
     * This method is called when the user wishes to switch the view (the UI).
     */
    public void switchView(){
        view.setVisible(false);
        view.dispose();

        if (currentViewType == ViewType.DROPDOWN) {
            view = new ListPlayerView(model);
            currentViewType = ViewType.LIST;
        } else {
            view = new DropdownPlayerView(model);
            currentViewType = ViewType.DROPDOWN;
        }

        controller.setPlayerView(view);
        view.setController(controller);
        view.setVisible(true);
    }

    private Path resolveMusicDirectory() {
        Path[] candidates = new Path[]{
                FileSystems.getDefault().getPath("resources"),
                FileSystems.getDefault().getPath("src"),
                FileSystems.getDefault().getPath("ES3-PracticaMVC-MusicPlayer", "src")
        };

        for (Path candidate : candidates) {
            if (Files.isDirectory(candidate)) {
                return candidate;
            }
        }

        return candidates[0];
    }

    public static void main (String[] args){

        new Application();

    }

}

