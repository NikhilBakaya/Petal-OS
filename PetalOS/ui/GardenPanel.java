package ui;

import dao.ProgressDAO;
import dao.StreakDAO;
import model.GardenStage;
import model.StreakInfo;
import util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Today's Growth tab - a purely visual, number-free representation of
 * today's effort. Seed -> Bud -> Bloom.
 */
public class GardenPanel extends JPanel {

    private static final Map<GardenStage, String> STAGE_MESSAGE = new HashMap<>();
    static {
        STAGE_MESSAGE.put(GardenStage.SEED, "Your garden is waiting. One session gets things growing.");
        STAGE_MESSAGE.put(GardenStage.BUD, "Something's growing. Keep going if you have it in you.");
        STAGE_MESSAGE.put(GardenStage.BLOOM, "Look at that - fully bloomed today. Nicely done.");
    }

    private final ProgressDAO progressDAO = new ProgressDAO();
    private final StreakDAO streakDAO = new StreakDAO();

    private JLabel emojiLabel;
    private JLabel stageLabel;
    private JLabel messageLabel;
    private JLabel streakLabel;

    public GardenPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BG_MAIN);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        buildUI();
        refresh();
    }

    private void buildUI() {
        JLabel title = new JLabel("Today's Growth");
        title.setFont(UITheme.titleFont(22));
        title.setForeground(UITheme.TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        JLabel subtitle = new JLabel("No numbers here - just how far today has grown.");
        subtitle.setFont(UITheme.bodyFont(13));
        subtitle.setForeground(UITheme.TEXT_MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(subtitle);
        add(Box.createVerticalStrut(20));

        emojiLabel = new JLabel("🌱");
        emojiLabel.setFont(UITheme.emojiFont(96));
        emojiLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(emojiLabel);
        add(Box.createVerticalStrut(10));

        stageLabel = new JLabel("Seed");
        stageLabel.setFont(UITheme.titleFont(18));
        stageLabel.setForeground(UITheme.TEXT_PRIMARY);
        stageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(stageLabel);
        add(Box.createVerticalStrut(10));

        messageLabel = new JLabel(" ");
        messageLabel.setFont(UITheme.bodyFont(13));
        messageLabel.setForeground(UITheme.TEXT_MUTED);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(messageLabel);
        add(Box.createVerticalStrut(20));

        streakLabel = new JLabel(" ");
        streakLabel.setFont(UITheme.bodyFont(14));
        streakLabel.setForeground(UITheme.STREAK_COLOR);
        streakLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(streakLabel);
    }

    /** Re-reads today's progress and streak from the database and updates the view. */
    public void refresh() {
        LocalDate today = LocalDate.now();
        int sessions = progressDAO.getSessionsForDate(today);
        GardenStage stage = GardenStage.fromSessions(sessions);

        emojiLabel.setText(stage.getEmoji());
        stageLabel.setText(stage.getLabel());
        messageLabel.setText(STAGE_MESSAGE.get(stage));

        StreakInfo streakInfo = streakDAO.getStreakInfo();
        if (streakInfo.getCurrentStreak() > 0) {
            streakLabel.setText("🔥 " + streakInfo.getCurrentStreak() + " day streak");
        } else {
            streakLabel.setText("Start a session today to begin a streak.");
        }
    }
}