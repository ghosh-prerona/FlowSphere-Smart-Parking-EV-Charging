package flowsphere;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class ResourceAnimatorPanel extends JPanel {
    private int activeCount = 3;
    private int totalCount = 5;
    public void setUtilisation(int active, int total) {
        this.totalCount = Math.max(0, total);
        this.activeCount = Math.max(0, Math.min(active, this.totalCount));
        repaint();
    }
    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(245, 247, 250));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(new Color(30, 41, 59));
            g2.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2.drawString("Live EV Charging Bay Infrastructure Status", 15, 22);
            int bayW = 100, bayH = 55, gap = 15, startX = 15, startY = 35;
            for (int i = 0; i < totalCount; i++) {
                int x = startX + i * (bayW + gap);
                boolean isActive = i < activeCount;
                g2.setColor(isActive ? new Color(16, 185, 129) : new Color(203, 213, 225));
                g2.fillRoundRect(x, startY, bayW, bayH, 8, 8);
                g2.setColor(isActive ? Color.WHITE : new Color(30, 41, 59));
                g2.setFont(new Font("SansSerif", Font.BOLD, 13));
                g2.drawString("Bay #" + (i + 1), x + 10, startY + 22);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
                g2.drawString(isActive ? "CHARGING" : "IDLE", x + 10, startY + 40);
            }
        } finally { g2.dispose(); }
    }
}
