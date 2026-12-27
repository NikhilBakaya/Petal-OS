package ui;

import dao.MoodDAO;
import model.Mood;
import util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Mood tab - pick how you're feeling, get a gentle response back.
 */
public class MoodPanel extends JPanel {

    private final MoodDAO moodDAO = new MoodDAO();
    private final Map<Mood, JButton> moodButtons = new HashMap<>();

    private JLabel responseLabel;

    public MoodPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BG_MAIN);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        buildUI();
        restoreTodayMood();
    }

    private void buildUI() {
        JLabel title = new JLabel("How are you feeling?");
        title.setFont(UITheme.titleFont(22));
        title.setForeground(UITheme.TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        JLabel subtitle = new JLabel("No wrong answer - this just helps PetalOS meet you where you are.");
        subtitle.setFont(UITheme.bodyFont(13));
        subtitle.setForeground(UITheme.TEXT_MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(subtitle);
        add(Box.createVerticalStrut(20));

        JPanel grid = new JPanel(new GridLayout(2, 2, 10, 10));
        grid.setBackground(UITheme.BG_MAIN);
        grid.setMaximumSize(new Dimension(340, 110));

        for (Mood mood : Mood.values()) {
            JButton btn = new JButton(mood.getEmoji() + "  " + mood.getLabel());
            styleMoodButton(btn, false);
            btn.addActionListener(e -> selectMood(mood));
            moodButtons.put(mood, btn);
            grid.add(btn);
        }
        grid.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(grid);
        add(Box.createVerticalStrut(16));

        responseLabel = new JLabel(" ");
        responseLabel.setFont(UITheme.bodyFont(14));
        responseLabel.setForeground(UITheme.TEXT_PRIMARY);
        responseLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        responseLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(responseLabel);
    }

    private void selectMood(Mood mood) {
        moodDAO.setMoodForDate(LocalDate.now(), mood);
        for (Map.Entry<Mood, JButton> entry : moodButtons.entrySet()) {
            styleMoodButton(entry.getValue(), entry.getKey() == mood);
        }
        responseLabel.setText("<html><div style='text-align: center; width: 300px;'>"
                + mood.getResponse() + "</div></html>");
    }

    private void restoreTodayMood() {
        Mood mood = moodDAO.getMoodForDate(LocalDate.now());
        if (mood != null) {
            selectMood(mood);
        }
    }

    private void styleMoodButton(JButton btn, boolean selected) {
        btn.setFocusPainted(false);
        btn.setBackground(selected ? UITheme.ACCENT : UITheme.ACCENT_SOFT);
        btn.setForeground(selected ? Color.WHITE : UITheme.TEXT_PRIMARY);
        btn.setFont(UITheme.bodyFont(13));
    }
}