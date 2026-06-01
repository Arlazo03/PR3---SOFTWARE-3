package view;

import controller.PlayerControllerInterface;


public interface PlayerViewInterface  { //TODO: You may need to complete this header



    /**
     * Links this view to the controller provided as input parameter
     * @param playerController
     */
    void setController(PlayerControllerInterface playerController);


    /**
     * This method SHOULD NOT be overridden in the concrete views.
     * The concrete views inherit its behaviour from the JFrame and no changes should be made.
     * @param bool
     */
    void setVisible(boolean bool);

    /**
     * The concrete views inherit this method from the JFrame.
     * In this case, the method should be overridden to do an additional thing BEFORE calling super.dispose
     */
    void dispose();
}

