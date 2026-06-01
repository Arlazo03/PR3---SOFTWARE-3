package view;


import domain.PlayerModelInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class ListPlayerView extends JFrame { //TODO: Complete class header
    private JButton btnStop = new JButton("⏹ Stop");
    private JButton btnSwitch = new JButton("⟳ Switch");
    private JList<String> songList = new JList<>();
    private JLabel lblStatus = new JLabel("Select a song to start");

    //TODO: Add missing attributes


    public ListPlayerView(PlayerModelInterface model) {

        //TODO: Do something with input model

        setTitle("MVC Audio Player");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);


        setLayout(new BorderLayout());
        add(new JScrollPane(songList), BorderLayout.CENTER);

        JPanel controls = new JPanel();
        controls.add(btnStop);
        controls.add(btnSwitch);
        add(controls, BorderLayout.SOUTH);

        setTextForLblStatus();
        add(lblStatus, BorderLayout.NORTH);


        //TODO: Populate JList with song list

        addClickedSongListener();
        addStopListener();
        addSwitchListener();



        //TODO: Add instruction to follow MVC pattern
    }



    private void addStopListener() {
        //TODO: Complete to capture stop button clicks
    }


    private void addClickedSongListener(){
        songList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                //TODO: Complete this to ensure that when a song/audio file is double clicked, it can be played
            }
        });
    }

    private void addSwitchListener(){
        //TODO: Complete to capture switch button clicks
    }

    private void setTextForLblStatus() {
        //TODO: Complete this. Show the appropriate status text in the UI, depending on whether a song is playing or not.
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
    public void dispose(){
        //TODO: Something should be done here, before disposing of the view.
        super.dispose();
    }
    

}
