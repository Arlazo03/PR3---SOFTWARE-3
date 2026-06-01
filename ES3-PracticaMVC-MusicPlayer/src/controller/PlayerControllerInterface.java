package controller;

import view.PlayerViewInterface;

public interface PlayerControllerInterface {

    /*THIS INTERFACE DOES NOT REQUIRE ANY CHANGES*/

    /**
     * This method sets the controller's view to the PlayerViewInterface provided as input parameter.
     * @param newView
     */
    void setPlayerView(PlayerViewInterface newView);

    /**
     * Carries out the steps to play the song/audio with the given filename.
     * @param filename
     */
    void playSelectedSong(String filename);

    /**
     * Carries out the steps to stop the song that is currently playing.
     */
    void stopSong();

    /**
     * This method is called by the view when the switch button is clicked
     */
    void switchView();

}
