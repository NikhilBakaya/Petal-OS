package ui;

import dao.MoodDAO;
import dao.ProgressDAO;
import dao.StreakDAO;
import model.GardenStage;
import model.Mood;
import model.StreakInfo;
import util.MusicPlayer;
import util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

/**
 * PetalOS main window: top bar (title, music toggle, End Day) + tabbed panels.
 */
public class MainFrame extends JFrame {

    private final StreakDAO streakDAO = new StreakDAO();
    private final MoodDAO moodDAO = new MoodDAO();
    private final ProgressDAO progressDAO = new ProgressDAO();
    private final MusicPlayer musicPlayer = new MusicPlayer();

    private FocusPanel focusPanel;
    private GardenPanel gardenPanel;
    private JButton musicButton;

    public MainFrame() {
        super("PetalOS");
        setSize(460, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.BG_MAIN);
        setLayout(new BorderLayout());

        // reset streak gently if a full day was missed since last launch
        streakDAO.resetStreakIfDayMissed(LocalDate.now());

        add(buildTopBar(), BorderLayout.NORTH);
        add(buildTabs(), BorderLayout.CENTER);
    }

    private JPanel buildTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(UITheme.BG_MAIN);
        topBar.setBorder(BorderFactory.createEmptyBorder(12, 16, 0, 16));

        JLabel appTitle = new JLabel("\uD83C\uDF38 PetalOS");
        appTitle.setFont(UITheme.titleFont(18));
        appTitle.setForeground(UITheme.TEXT_PRIMARY);
        topBar.add(appTitle, BorderLayout.WEST);

        JPanel rightControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightControls.setBackground(UITheme.BG_MAIN);

        musicButton = new JButton(musicPlayer.isAvailable() ? "\uD83C\uDFB5 Off" : "\uD83C\uDFB5 N/A");
        musicButton.setFocusPainted(false);
        musicButton.setBackground(UITheme.ACCENT_SOFT);
        musicButton.setForeground(UITheme.TEXT_PRIMARY);
        musicButton.setFont(UITheme.bodyFont(12));
        musicButton.setEnabled(musicPlayer.isAvailable());
        musicButton.addActionListener(e -> toggleMusic());
        rightControls.add(musicButton);

        if (musicPlayer.hasMultipleTracks()) {
            JButton skipButton = new JButton("\u23ED");
            skipButton.setFocusPainted(false);
            skipButton.setBackground(UITheme.ACCENT_SOFT);
            skipButton.setForeground(UITheme.TEXT_PRIMARY);
            skipButton.setFont(UITheme.bodyFont(12));
            skipButton.setToolTipText("Next track");
            skipButton.addActionListener(e -> musicPlayer.next());
            rightControls.add(skipButton);
        }

        JButton endDayButton = new JButton("End Day");
        endDayButton.setFocusPainted(false);
        endDayButton.setBackground(UITheme.ACCENT);
        endDayButton.setForeground(Color.WHITE);
        endDayButton.setFont(UITheme.bodyFont(12));
        endDayButton.addActionListener(e -> endDay());
        rightControls.add(endDayButton);

        topBar.add(rightControls, BorderLayout.EAST);
        return topBar;
    }

    private JTabbedPane buildTabs() {
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(UITheme.bodyFont(13));

        gardenPanel = new GardenPanel();
        focusPanel = new FocusPanel(gardenPanel);

        tabbedPane.addTab("Focus", focusPanel);
        tabbedPane.addTab("Garden", gardenPanel);
        tabbedPane.addTab("Mood", new MoodPanel());
        tabbedPane.addTab("Notes", new NotesPanel());

        return tabbedPane;
    }

    private void toggleMusic() {
        boolean playing = musicPlayer.toggle();
        musicButton.setText(playing ? "\uD83C\uDFB5 On" : "\uD83C\uDFB5 Off");
    }

    private void endDay() {
        focusPanel.stopActiveTimer();
        musicPlayer.stop();

        LocalDate today = LocalDate.now();
        int sessions = progressDAO.getSessionsForDate(today);
        GardenStage stage = GardenStage.fromSessions(sessions);
        StreakInfo streakInfo = streakDAO.getStreakInfo();
        Mood mood = moodDAO.getMoodForDate(today);

        new WrapUpDialog(this, stage, streakInfo, mood).setVisible(true);
    }
}