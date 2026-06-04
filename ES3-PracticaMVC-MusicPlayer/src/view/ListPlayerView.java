package view;

import controller.PlayerControllerInterface;
import domain.PlayerModelInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Observable;
import java.util.Observer;

public class ListPlayerView extends JFrame implements PlayerViewInterface, Observer {

    private JButton btnStop = new JButton("Stop");
    private JButton btnSwitch = new JButton("Switch");
    private JList<String> songList = new JList<>();
    private JLabel lblStatus = new JLabel("Select a song to start");

    private PlayerModelInterface model;
    private PlayerControllerInterface controller;

    public ListPlayerView(PlayerModelInterface model) {
        this.model = model;
        ((Observable) model).addObserver(this);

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
        setSongListData(model.getFileNameList().toArray(new String[0]));

        addClickedSongListener();
        addStopListener();
        addSwitchListener();
    }

    @Override
    public void setController(PlayerControllerInterface playerController) {
        this.controller = playerController;
    }

    @Override
    public void update(Observable o, Object arg) {
        SwingUtilities.invokeLater(() -> {
            setSongListData(model.getFileNameList().toArray(new String[0]));
            setTextForLblStatus();
        });
    }

    @Override
    public void dispose() {
        ((Observable) model).deleteObserver(this);
        super.dispose();
    }

    private void addStopListener() {
        btnStop.addActionListener(e -> {
            if (controller != null) {
                controller.stopSong();
            }
        });
    }

    private void addClickedSongListener() {
        songList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && controller != null && !songList.isSelectionEmpty()) {
                    controller.playSelectedSong(songList.getSelectedValue());
                }
            }
        });
    }

    private void addSwitchListener() {
        btnSwitch.addActionListener(e -> {
            if (controller != null) {
                controller.switchView();
            }
        });
    }

    private void setTextForLblStatus() {
        lblStatus.setText(model.isSongPlaying()
                ? "Playing: " + model.getCurrentSongName()
                : "No song is playing");
    }

    private void setSongListData(String[] names) {
        String selectedSong = songList.getSelectedValue();
        songList.setListData(names);
        if (selectedSong != null) {
            songList.setSelectedValue(selectedSong, true);
        }
    }
}
