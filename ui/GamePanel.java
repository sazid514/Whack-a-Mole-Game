package ui;

import logic.GameEngine;
import model.GameState;
import util.Constants;
import util.CursorFactory;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Rectangle2D;

/**
 * Game-er drawing area: background, hole, mole ar click handle kore.
 */
public class GamePanel extends JPanel {
    private final GameEngine engine;
    private final Timer hitEffectTimer;
    private int hitHole = -1;

    public GamePanel(GameEngine engine) {
        this.engine = engine;
        setPreferredSize(new Dimension(Constants.WINDOW_WIDTH, Constants.GAME_HEIGHT));
        setCursor(CursorFactory.createHammerCursor());

        hitEffectTimer = new Timer(350, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hitHole = -1;
                repaint();
            }
        });
        hitEffectTimer.setRepeats(false);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleClick(e.getPoint());
            }
        });
    }

    private void handleClick(Point p) {
        for (int i = 0; i < Constants.HOLE_COUNT; i++) {
            if (clickArea(i).contains(p)) {
                if (engine.hit(i)) {
                    hitHole = i;
                    hitEffectTimer.restart();
                    repaint();
                }
                return;
            }
        }
    }

    // ---------- Position helpers ----------

    private double holeWidth() { return getWidth() * 0.2; }

    private double holeHeight() { return holeWidth() * 0.38; }

    private double centerX(int hole) {
        int col = hole % Constants.HOLE_COLS;
        return getWidth() * (col + 0.5) / Constants.HOLE_COLS;
    }

    private double centerY(int hole) {
        int row = hole / Constants.HOLE_COLS;
        return getHeight() * (0.52 + row * 0.27);
    }

    private Rectangle2D clickArea(int hole) {
        double w = holeWidth();
        return new Rectangle2D.Double(centerX(hole) - w / 2, centerY(hole) - w * 0.95,
                w, w * 0.95 + holeHeight() / 2);
    }

    // ---------- Painting ----------

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawBackground(g2);

        GameState state = engine.getState();
        for (int i = 0; i < Constants.HOLE_COUNT; i++) {
            drawHole(g2, i, state.getActiveHole() == i);
            if (hitHole == i) {
                drawHitEffect(g2, i);
            }
        }

        if (!state.isRunning()) {
            drawIdleMessage(g2);
        }
        g2.dispose();
    }

    private void drawBackground(Graphics2D g2) {
        int w = getWidth(), h = getHeight();
        g2.setPaint(new GradientPaint(0, 0, Constants.SKY_TOP, 0, h * 0.4f, Constants.SKY_BOTTOM));
        g2.fillRect(0, 0, w, h);

        // clouds
        g2.setColor(new Color(255, 255, 255, 220));
        g2.fillOval((int) (w * 0.10), (int) (h * 0.08), 110, 36);
        g2.fillOval((int) (w * 0.15), (int) (h * 0.04), 70, 40);
        g2.fillOval((int) (w * 0.65), (int) (h * 0.12), 130, 38);
        g2.fillOval((int) (w * 0.72), (int) (h * 0.07), 80, 40);

        // far hills
        g2.setColor(new Color(150, 210, 110));
        g2.fillOval(-w / 4, (int) (h * 0.22), (int) (w * 0.8), (int) (h * 0.35));
        g2.setColor(new Color(130, 195, 95));
        g2.fillOval((int) (w * 0.35), (int) (h * 0.25), (int) (w * 0.85), (int) (h * 0.32));

        // grass
        g2.setPaint(new GradientPaint(0, h * 0.38f, Constants.GRASS_TOP, 0, h, Constants.GRASS_BOTTOM));
        g2.fillRect(0, (int) (h * 0.38), w, h);
    }

    private void drawHole(Graphics2D g2, int hole, boolean hasMole) {
        double cx = centerX(hole), cy = centerY(hole);
        double hw = holeWidth(), hh = holeHeight();

        // dirt mound
        g2.setColor(Constants.DIRT_LIGHT);
        g2.fillOval((int) (cx - hw * 0.62), (int) (cy - hh * 0.75), (int) (hw * 1.24), (int) (hh * 1.9));

        // hole (dark)
        g2.setColor(Constants.DIRT_DARK);
        g2.fillOval((int) (cx - hw / 2), (int) (cy - hh / 2), (int) hw, (int) hh);

        if (hasMole) {
            Shape oldClip = g2.getClip();
            g2.clip(new Rectangle2D.Double(cx - hw, cy - hw * 2, hw * 2, hw * 2)); // cy porjonto
            drawMole(g2, cx, cy, hw * 0.43);
            g2.setClip(oldClip);
        }

        // front rim
        g2.setColor(Constants.DIRT_LIGHT);
        g2.setStroke(new BasicStroke(4f));
        g2.drawArc((int) (cx - hw / 2), (int) (cy - hh / 2), (int) hw, (int) hh, 180, 180);
    }

    private void drawMole(Graphics2D g2, double cx, double cy, double r) {
        // body
        g2.setColor(Constants.MOLE_BODY);
        g2.fillOval((int) (cx - r), (int) (cy - 1.9 * r), (int) (2 * r), (int) (2.4 * r));
        // face patch
        g2.setColor(new Color(225, 195, 160));
        g2.fillOval((int) (cx - 0.7 * r), (int) (cy - 1.3 * r), (int) (1.4 * r), (int) (1.0 * r));
        // eyes
        g2.setColor(Color.WHITE);
        g2.fillOval((int) (cx - 0.55 * r), (int) (cy - 1.55 * r), (int) (0.5 * r), (int) (0.5 * r));
        g2.fillOval((int) (cx + 0.05 * r), (int) (cy - 1.55 * r), (int) (0.5 * r), (int) (0.5 * r));
        g2.setColor(Color.BLACK);
        g2.fillOval((int) (cx - 0.38 * r), (int) (cy - 1.4 * r), (int) (0.2 * r), (int) (0.2 * r));
        g2.fillOval((int) (cx + 0.22 * r), (int) (cy - 1.4 * r), (int) (0.2 * r), (int) (0.2 * r));
        // nose
        g2.setColor(new Color(240, 130, 150));
        g2.fillOval((int) (cx - 0.2 * r), (int) (cy - 1.1 * r), (int) (0.4 * r), (int) (0.3 * r));
        // teeth
        g2.setColor(Color.WHITE);
        g2.fillRect((int) (cx - 0.2 * r), (int) (cy - 0.78 * r), (int) (0.17 * r), (int) (0.25 * r));
        g2.fillRect((int) (cx + 0.03 * r), (int) (cy - 0.78 * r), (int) (0.17 * r), (int) (0.25 * r));
    }

    private void drawHitEffect(Graphics2D g2, int hole) {
        double cx = centerX(hole), cy = centerY(hole);
        g2.setFont(new Font("SansSerif", Font.BOLD, 28));
        g2.setColor(new Color(255, 80, 40));
        String text = "BONK! +" + Constants.POINTS_PER_HIT;
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(text, (int) (cx - fm.stringWidth(text) / 2.0), (int) (cy - holeWidth() * 0.8));
    }

    private void drawIdleMessage(Graphics2D g2) {
        g2.setColor(new Color(0, 0, 0, 110));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 30));
        String msg = "Difficulty select kore \"Start Game\" press koro";
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(msg, (getWidth() - fm.stringWidth(msg)) / 2, getHeight() / 2);
    }
}
