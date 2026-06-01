package view;


import domain.PlayerModelInterface;

import javax.swing.*;
import java.awt.*;


public class DropdownPlayerView extends JFrame  { //TODO: Complete class header
    private JComboBox<String> songDropdown = new JComboBox<>();
    private JButton btnPlay = new JButton("▶ Play");
    private JButton btnStop = new JButton("⏹ Stop");
    private JButton btnSwitch = new JButton("⟳ Switch");

    private JLabel lblStatus;

    //TODO: Add missing attributes

    public DropdownPlayerView(PlayerModelInterface model) {
        //TODO: Do something with input model


        setTitle("Compact MVC Player");
        setSize(350, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());


        add(new JLabel("Select Song:"));
        add(songDropdown);

        add(btnPlay);
        add(btnStop);
        add(btnSwitch);

        setTextForLblStatus();
        add(lblStatus);

        //TODO: Populate dropdown with song list

        addPlayListener();
        addStopListener();
        addSwitchListener();

        //TODO: Add instruction to follow MVC pattern

    }

    private void setTextForLblStatus() {
        //TODO: Complete this. Show the appropriate status text in the UI, depending on whether a song is playing or not.
    }

    private void addPlayListener(){
        //TODO: Complete to capture play button clicks
    }

    private void addStopListener() {
        //TODO: Complete to capture stop button clicks
    }

    private void addSwitchListener(){
        //TODO: Complete to capture switch button clicks
    }

    /**
     * Adds the songs' names in the input array in the appropiate area of the UI,
     * so that they can be shown to the user.
     * @param names
     */
    private void setSongListData(String[] names) {
        //TODO: This may help you populate the song list in the UI

    }


    @Override
    public void dispose() {
        //TODO: Something should be done here, before disposing of the view.
        super.dispose();
    }

}
