package ui;

import dao.NoteDAO;
import util.UITheme;

import javax.swing.*;
import java.awt.*;

/**
 * Notes tab - reflections, thoughts, or plans, saved locally in MySQL.
 */
public class NotesPanel extends JPanel {

    private final NoteDAO noteDAO = new NoteDAO();

    private JTextArea textArea;
    private JLabel statusLabel;

    public NotesPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BG_MAIN);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        buildUI();
    }

    private void buildUI() {
        JLabel title = new JLabel("Notes");
        title.setFont(UITheme.titleFont(22));
        title.setForeground(UITheme.TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        JLabel subtitle = new JLabel("Reflections, plans, or whatever's on your mind.");
        subtitle.setFont(UITheme.bodyFont(13));
        subtitle.setForeground(UITheme.TEXT_MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(subtitle);
        add(Box.createVerticalStrut(16));

        textArea = new JTextArea(noteDAO.getNotes());
        textArea.setFont(UITheme.bodyFont(14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(UITheme.BG_CARD);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(380, 260));
        scrollPane.setMaximumSize(new Dimension(380, 260));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(scrollPane);
        add(Box.createVerticalStrut(16));

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        controls.setBackground(UITheme.BG_MAIN);

        JButton saveButton = new JButton("Save");
        saveButton.setFocusPainted(false);
        saveButton.setBackground(UITheme.ACCENT);
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(UITheme.bodyFont(14));
        saveButton.addActionListener(e -> save());
        controls.add(saveButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setFocusPainted(false);
        clearButton.setBackground(UITheme.DANGER_SOFT);
        clearButton.setForeground(UITheme.TEXT_PRIMARY);
        clearButton.setFont(UITheme.bodyFont(14));
        clearButton.addActionListener(e -> clear());
        controls.add(clearButton);

        controls.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(controls);
        add(Box.createVerticalStrut(10));

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.bodyFont(12));
        statusLabel.setForeground(UITheme.TEXT_MUTED);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(statusLabel);
    }

    private void save() {
        noteDAO.saveNotes(textArea.getText().trim());
        statusLabel.setText("Saved.");
    }

    private void clear() {
        textArea.setText("");
        noteDAO.clearNotes();
        statusLabel.setText("Cleared.");
    }
}