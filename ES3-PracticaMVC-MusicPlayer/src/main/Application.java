package main;

import controller.PlayerControllerInterface;
import domain.DirectoryWatcher;
import domain.PlayerModel;
import domain.PlayerModelInterface;
import view.DropdownPlayerView;
import view.PlayerViewInterface;
import view.ViewType;

import java.nio.file.FileSystems;
import java.nio.file.Path;

public class Application {

    private Path directoryPath;
    private PlayerModelInterface model;
    private PlayerViewInterface view;
    private DirectoryWatcher watcher;
    private PlayerControllerInterface controller;
    private ViewType currentViewType;

    public Application(){
        directoryPath = FileSystems.getDefault().getPath("resources");
        model = new PlayerModel(directoryPath);
        view = new DropdownPlayerView(model);
        currentViewType = ViewType.DROPDOWN;
        watcher = new DirectoryWatcher(directoryPath,model);

        // TODO: Create controller

        view.setVisible(true);
    }

    /**
     * This method is called when the user wishes to switch the view (the UI).
     */
    public void switchView(){
        //TODO: Some guidance
        //1. Hide current view
        //2. Dispose of the view/UI (we do NOT want to exit and shutdown)
        //3. Prepare the new view and make sure that all relevant attributes are updated
        //4. Make changes so that view and controller and properly linked
        //5. Show new view
    }

    public static void main (String[] args){

        new Application();

    }

}

