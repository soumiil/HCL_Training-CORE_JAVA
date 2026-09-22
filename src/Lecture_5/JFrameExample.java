package Lecture_5;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.Timer;

public class JFrameExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Rotating Fan");
        FanPanel fanPanel = new FanPanel();
        JToggleButton powerButton = new JToggleButton("Fan: OFF");

        Timer rotationTimer = new Timer(30, event -> {
            fanPanel.rotate();
            fanPanel.repaint();
        });

        powerButton.addActionListener(event -> {
            boolean isOn = powerButton.isSelected();
            powerButton.setText(isOn ? "Fan: ON" : "Fan: OFF");
            if (isOn) {
                rotationTimer.start();
            } else {
                rotationTimer.stop();
            }
        });

        JPanel controls = new JPanel();
        controls.add(new JLabel("Power"));
        controls.add(powerButton);

        frame.add(fanPanel, BorderLayout.CENTER);
        frame.add(controls, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static class FanPanel extends JPanel {
        private double angle;

        FanPanel() {
            setBackground(new Color(235, 241, 245));
            setPreferredSize(new Dimension(500, 420));
        }

        void rotate() {
            angle += Math.PI / 18;
            if (angle >= Math.PI * 2) {
                angle -= Math.PI * 2;
            }
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int centerX = getWidth() / 2;
            int centerY = getHeight() / 2 - 20;
            int radius = Math.min(getWidth(), getHeight()) / 3;

            g.setColor(Color.WHITE);
            g.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
            g.setColor(new Color(50, 70, 82));
            g.setStroke(new BasicStroke(4));
            g.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);

            AffineTransform original = g.getTransform();
            g.rotate(angle, centerX, centerY);
            g.setColor(new Color(53, 145, 180));
            for (int blade = 0; blade < 4; blade++) {
                g.rotate(Math.PI / 2, centerX, centerY);
                g.fillRoundRect(centerX - 14, centerY - radius + 22, 28, radius - 28, 14, 14);
            }
            g.setTransform(original);

            g.setColor(new Color(35, 54, 64));
            g.fillOval(centerX - 18, centerY - 18, 36, 36);
            g.dispose();
        }
    }
}
