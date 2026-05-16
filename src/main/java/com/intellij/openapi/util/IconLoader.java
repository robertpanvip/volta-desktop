package com.intellij.openapi.util;

import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;

public class IconLoader {
    private static final int DEFAULT_ICON_SIZE = 12;

    public static Icon getIcon(String path, Class<?> clazz) {
        URL url = clazz.getResource(path);
        if (url != null) {
            if (path.endsWith(".svg")) {
                return loadSvgIcon(url);
            }
            return new ImageIcon(url);
        }
        return createDefaultIcon();
    }

    public static Icon getIcon(String path) {
        URL url = IconLoader.class.getClassLoader().getResource(path);
        if (url != null) {
            if (path.endsWith(".svg")) {
                return loadSvgIcon(url);
            }
            return new ImageIcon(url);
        }
        return createDefaultIcon();
    }

    private static Icon createDefaultIcon() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int size = DEFAULT_ICON_SIZE;
                g2d.setColor(new Color(0x4CAF50));
                g2d.fill(new RoundRectangle2D.Double(x, y, size, size, 3, 3));
                
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Arial", Font.BOLD, 9));
                FontMetrics fm = g2d.getFontMetrics();
                String text = "N";
                int textX = x + (size - fm.stringWidth(text)) / 2;
                int textY = y + (size - fm.getHeight()) / 2 + fm.getAscent();
                g2d.drawString(text, textX, textY);
                
                g2d.dispose();
            }

            @Override
            public int getIconWidth() {
                return DEFAULT_ICON_SIZE;
            }

            @Override
            public int getIconHeight() {
                return DEFAULT_ICON_SIZE;
            }
        };
    }

    private static Icon loadSvgIcon(URL url) {
        try {
            System.out.println("Loading SVG icon from: " + url);
            try (InputStream inputStream = url.openStream()) {
                PNGTranscoder transcoder = new PNGTranscoder();
                
                transcoder.addTranscodingHint(PNGTranscoder.KEY_WIDTH, (float) DEFAULT_ICON_SIZE);
                transcoder.addTranscodingHint(PNGTranscoder.KEY_HEIGHT, (float) DEFAULT_ICON_SIZE);
                transcoder.addTranscodingHint(PNGTranscoder.KEY_FORCE_TRANSPARENT_WHITE, Boolean.FALSE);

                TranscoderInput input = new TranscoderInput(inputStream);
                
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                TranscoderOutput output = new TranscoderOutput(outputStream);
                
                System.out.println("Transcoding SVG...");
                transcoder.transcode(input, output);
                System.out.println("Transcoding done, size: " + outputStream.size());
                
                byte[] pngBytes = outputStream.toByteArray();
                BufferedImage image = ImageIO.read(new ByteArrayInputStream(pngBytes));
                
                if (image != null) {
                    System.out.println("SVG icon loaded successfully");
                    return new ImageIcon(image);
                }
            }
        } catch (Exception e) {
            System.err.println("Failed to load SVG icon: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("Using default icon");
        return createDefaultIcon();
    }
}
