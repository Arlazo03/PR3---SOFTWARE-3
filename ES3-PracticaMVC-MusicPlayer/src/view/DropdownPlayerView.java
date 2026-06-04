package view;

import controller.PlayerControllerInterface;
import domain.PlayerModelInterface;

import javax.swing.*;
import java.awt.*;
import java.util.Observable;
import java.util.Observer;

public class DropdownPlayerView extends JFrame implements PlayerViewInterface, Observer {

    private JComboBox<String> songDropdown = new JComboBox<>();
    private JButton btnPlay = new JButton("Play");
    private JButton btnStop = new JButton("Stop");
    private JButton btnSwitch = new JButton("Switch");
    private JLabel lblStatus;

    private PlayerModelInterface model;
    private PlayerControllerInterface controller;

    public DropdownPlayerView(PlayerModelInterface model) {
        this.model = model;
        ((Observable) model).addObserver(this);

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
        setSongListData(model.getFileNameList().toArray(new String[0]));

        addPlayListener();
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

    private void setTextForLblStatus() {
        String text = model.isSongPlaying()
                ? "Playing: " + model.getCurrentSongName()
                : "No song is playing";
        if (lblStatus == null) {
            lblStatus = new JLabel(text);
        } else {
            lblStatus.setText(text);
        }
    }

    private void addPlayListener() {
        btnPlay.addActionListener(e -> {
            if (controller != null && songDropdown.getSelectedItem() != null) {
                controller.playSelectedSong(songDropdown.getSelectedItem().toString());
            }
        });
    }

    private void addStopListener() {
        btnStop.addActionListener(e -> {
            if (controller != null) {
                controller.stopSong();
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

    private void setSongListData(String[] names) {
        String selectedSong = (String) songDropdown.getSelectedItem();
        songDropdown.removeAllItems();
        for (String name : names) {
            songDropdown.addItem(name);
        }
        if (selectedSong != null) {
            songDropdown.setSelectedItem(selectedSong);
        }
    }
}
