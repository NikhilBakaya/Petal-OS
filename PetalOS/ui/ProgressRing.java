package ui;

import util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;

/**
 * A soft circular progress ring - fills clockwise as a focus session
 * progresses. Draws itself independent of the timer label placed on
 * top of it (FocusPanel overlays them with a fixed-size layout).
 */
public class ProgressRing extends JPanel {

    private double progress = 0.0; // 0.0 (just started) .. 1.0 (complete)
    private final int diameter;
    private final int strokeWidth;

    public ProgressRing(int diameter, int strokeWidth) {
        this.diameter = diameter;
        this.strokeWidth = strokeWidth;
        setOpaque(false);
        setPreferredSize(new Dimension(diameter, diameter));
        setMaximumSize(new Dimension(diameter, diameter));
        setMinimumSize(new Dimension(diameter, diameter));
    }

    /** 0.0 = no progress (full circle empty), 1.0 = session complete (full circle filled). */
    public void setProgress(double progress) {
        this.progress = Math.max(0.0, Math.min(1.0, progress));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int inset = strokeWidth / 2 + 2;
        int size = diameter - inset * 2;
        int x = (getWidth() - diameter) / 2 + inset;
        int y = (getHeight() - diameter) / 2 + inset;

        // track (the empty background ring)
        g2.setStroke(new BasicStroke(strokeWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(UITheme.ACCENT_SOFT);
        g2.draw(new Ellipse2D.Double(x, y, size, size));

        // progress arc (starts at 12 o'clock, sweeps clockwise)
        if (progress > 0) {
            double angle = 360.0 * progress;
            g2.setColor(UITheme.ACCENT);
            Arc2D arc = new Arc2D.Double(x, y, size, size, 90, -angle, Arc2D.OPEN);
            g2.draw(arc);
        }

        g2.dispose();
    }
}
