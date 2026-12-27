package ui;

import model.GardenStage;
import model.Mood;
import model.StreakInfo;
import util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * End of Day wrap-up: shown after the timer is stopped, gives a gentle
 * summary of the day and encourages rest rather than guilt.
 */
public class WrapUpDialog extends JDialog {

    private static final Map<GardenStage, String> CLOSING_MESSAGE = new HashMap<>();
    static {
        CLOSING_MESSAGE.put(GardenStage.SEED, "Today didn't go as planned, and that's okay. Tomorrow is a fresh seed.");
        CLOSING_MESSAGE.put(GardenStage.BUD, "You showed up today. That's the whole point. Rest well.");
        CLOSING_MESSAGE.put(GardenStage.BLOOM, "You gave today real effort. Let it go now - rest is next.");
    }

    public WrapUpDialog(JFrame owner, GardenStage stage, StreakInfo streakInfo, Mood mood) {
        super(owner, "End of Day", true);
        setSize(380, 420);
        setResizable(false);
        setLocationRelativeTo(owner);
        getContentPane().setBackground(UITheme.BG_MAIN);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(UITheme.BG_MAIN);
        panel.setBorder(BorderFactory.createEmptyBorder(24, 20, 20, 20));

        JLabel title = new JLabel("Day Wrap-Up");
        title.setFont(UITheme.titleFont(20));
        title.setForeground(UITheme.TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(title);
        panel.add(Box.createVerticalStrut(14));

        JLabel emojiLabel = new JLabel(stage.getEmoji());
        emojiLabel.setFont(UITheme.emojiFont(72));
        emojiLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(emojiLabel);

        JLabel stageLabel = new JLabel(stage.getLabel());
        stageLabel.setFont(UITheme.titleFont(16));
        stageLabel.setForeground(UITheme.TEXT_PRIMARY);
        stageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(stageLabel);
        panel.add(Box.createVerticalStrut(14));

        if (streakInfo.getCurrentStreak() > 0) {
            JLabel streakLabel = new JLabel("\uD83D\uDD25 " + streakInfo.getCurrentStreak() + " day streak");
            streakLabel.setFont(UITheme.bodyFont(14));
            streakLabel.setForeground(UITheme.TEXT_PRIMARY);
            streakLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(streakLabel);
            panel.add(Box.createVerticalStrut(8));
        }

        if (mood != null) {
            JLabel moodLabel = new JLabel("Mood today: " + mood.getLabel());
            moodLabel.setFont(UITheme.bodyFont(13));
            moodLabel.setForeground(UITheme.TEXT_MUTED);
            moodLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(moodLabel);
            panel.add(Box.createVerticalStrut(8));
        }

        JLabel messageLabel = new JLabel("<html><div style='text-align: center; width: 260px;'>"
                + CLOSING_MESSAGE.get(stage) + "</div></html>");
        messageLabel.setFont(UITheme.bodyFont(13));
        messageLabel.setForeground(UITheme.TEXT_MUTED);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalStrut(6));
        panel.add(messageLabel);
        panel.add(Box.createVerticalStrut(20));

        JButton closeButton = new JButton("Close");
        closeButton.setFocusPainted(false);
        closeButton.setBackground(UITheme.ACCENT);
        closeButton.setForeground(Color.WHITE);
        closeButton.setFont(UITheme.bodyFont(14));
        closeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeButton.addActionListener(e -> dispose());
        panel.add(closeButton);

        setContentPane(panel);
    }
}