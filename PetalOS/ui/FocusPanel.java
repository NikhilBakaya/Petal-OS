package ui;

import dao.ProgressDAO;
import dao.StreakDAO;
import util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

/**
 * The Focus tab: pick a duration, start/pause/resume/restart,
 * and grow the garden when a session completes.
 */
public class FocusPanel extends JPanel {

    private static final int[] DURATIONS = {15, 25, 35};

    private final ProgressDAO progressDAO = new ProgressDAO();
    private final StreakDAO streakDAO = new StreakDAO();
    private final GardenPanel gardenPanel; // notified on session completion

    private int selectedMinutes = DURATIONS[1];
    private int remainingSeconds = selectedMinutes * 60;
    private boolean running = false;

    private javax.swing.Timer swingTimer;
    private JLabel timeLabel;
    private JLabel statusLabel;
    private JButton startPauseButton;
    private JButton[] durationButtons;

    public FocusPanel(GardenPanel gardenPanel) {
        this.gardenPanel = gardenPanel;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BG_MAIN);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        buildUI();
    }

    private void buildUI() {
        JLabel title = new JLabel("Focus Session");
        title.setFont(UITheme.titleFont(22));
        title.setForeground(UITheme.TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        JLabel subtitle = new JLabel("Pick a length. Just show up - that's the whole job.");
        subtitle.setFont(UITheme.bodyFont(13));
        subtitle.setForeground(UITheme.TEXT_MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(subtitle);
        add(Box.createVerticalStrut(20));

        JPanel durationRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        durationRow.setBackground(UITheme.BG_MAIN);
        durationButtons = new JButton[DURATIONS.length];
        for (int i = 0; i < DURATIONS.length; i++) {
            int minutes = DURATIONS[i];
            JButton btn = new JButton(minutes + " min");
            styleDurationButton(btn, minutes == selectedMinutes);
            btn.addActionListener(e -> selectDuration(minutes));
            durationButtons[i] = btn;
            durationRow.add(btn);
        }
        durationRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(durationRow);
        add(Box.createVerticalStrut(16));

        timeLabel = new JLabel(formatTime(remainingSeconds));
        timeLabel.setFont(UITheme.titleFont(48));
        timeLabel.setForeground(UITheme.TEXT_PRIMARY);
        timeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(timeLabel);
        add(Box.createVerticalStrut(16));

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        controls.setBackground(UITheme.BG_MAIN);

        startPauseButton = new JButton("Start");
        stylePrimaryButton(startPauseButton);
        startPauseButton.addActionListener(e -> toggleStartPause());
        controls.add(startPauseButton);

        JButton restartButton = new JButton("Restart");
        styleSecondaryButton(restartButton);
        restartButton.addActionListener(e -> restart());
        controls.add(restartButton);

        controls.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(controls);
        add(Box.createVerticalStrut(16));

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.bodyFont(13));
        statusLabel.setForeground(UITheme.TEXT_MUTED);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(statusLabel);

        swingTimer = new javax.swing.Timer(1000, e -> tick());
    }

    // ---------- duration selection ----------

    private void selectDuration(int minutes) {
        if (running) {
            return; // don't allow changing duration mid-session
        }
        selectedMinutes = minutes;
        remainingSeconds = minutes * 60;
        timeLabel.setText(formatTime(remainingSeconds));
        for (int i = 0; i < DURATIONS.length; i++) {
            styleDurationButton(durationButtons[i], DURATIONS[i] == minutes);
        }
    }

    // ---------- controls ----------

    private void toggleStartPause() {
        if (running) {
            pause();
        } else {
            start();
        }
    }

    private void start() {
        running = true;
        startPauseButton.setText("Pause");
        statusLabel.setText("Focusing... you've got this.");
        swingTimer.start();
    }

    private void pause() {
        running = false;
        startPauseButton.setText("Resume");
        statusLabel.setText("Paused. Resume whenever you're ready.");
        swingTimer.stop();
    }

    private void restart() {
        running = false;
        swingTimer.stop();
        remainingSeconds = selectedMinutes * 60;
        timeLabel.setText(formatTime(remainingSeconds));
        startPauseButton.setText("Start");
        statusLabel.setText(" ");
    }

    private void tick() {
        if (remainingSeconds <= 0) {
            completeSession();
            return;
        }
        remainingSeconds--;
        timeLabel.setText(formatTime(remainingSeconds));
    }

    private void completeSession() {
        running = false;
        swingTimer.stop();
        startPauseButton.setText("Start");
        statusLabel.setText("Session complete. Your garden just grew.");
        remainingSeconds = selectedMinutes * 60;
        timeLabel.setText(formatTime(remainingSeconds));

        LocalDate today = LocalDate.now();
        progressDAO.incrementSessionsForDate(today);
        streakDAO.registerSessionCompleted(today);

        if (gardenPanel != null) {
            gardenPanel.refresh();
        }
    }

    /** Used by the End of Day wrap-up to stop any running session. */
    public void stopActiveTimer() {
        running = false;
        swingTimer.stop();
        startPauseButton.setText("Start");
    }

    // ---------- styling helpers ----------

    private void styleDurationButton(JButton btn, boolean selected) {
        btn.setFocusPainted(false);
        btn.setBackground(selected ? UITheme.ACCENT : UITheme.ACCENT_SOFT);
        btn.setForeground(selected ? Color.WHITE : UITheme.TEXT_PRIMARY);
        btn.setFont(UITheme.bodyFont(13));
    }

    private void stylePrimaryButton(JButton btn) {
        btn.setFocusPainted(false);
        btn.setBackground(UITheme.ACCENT);
        btn.setForeground(Color.WHITE);
        btn.setFont(UITheme.bodyFont(14));
    }

    private void styleSecondaryButton(JButton btn) {
        btn.setFocusPainted(false);
        btn.setBackground(UITheme.ACCENT_SOFT);
        btn.setForeground(UITheme.TEXT_PRIMARY);
        btn.setFont(UITheme.bodyFont(14));
    }

    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}