package com.intellij.openapi.fileChooser;

import com.intellij.openapi.project.Project;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;

public class FileChooser {
    private static Image appIcon;

    static {
        try {
            java.net.URL iconUrl = FileChooser.class.getResource("/icons/node.svg");
            if (iconUrl != null) {
                org.apache.batik.transcoder.image.PNGTranscoder transcoder = new org.apache.batik.transcoder.image.PNGTranscoder();
                transcoder.addTranscodingHint(org.apache.batik.transcoder.image.PNGTranscoder.KEY_WIDTH, 64f);
                transcoder.addTranscodingHint(org.apache.batik.transcoder.image.PNGTranscoder.KEY_HEIGHT, 64f);
                
                org.apache.batik.transcoder.TranscoderInput input = new org.apache.batik.transcoder.TranscoderInput(iconUrl.openStream());
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                org.apache.batik.transcoder.TranscoderOutput output = new org.apache.batik.transcoder.TranscoderOutput(outputStream);
                
                transcoder.transcode(input, output);
                
                byte[] pngBytes = outputStream.toByteArray();
                BufferedImage image = ImageIO.read(new ByteArrayInputStream(pngBytes));
                if (image != null) {
                    appIcon = image;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void setFileChooserIcon(JFileChooser fileChooser) {
        if (appIcon != null) {
            try {
                JDialog dialog = (JDialog) SwingUtilities.getAncestorOfClass(JDialog.class, fileChooser);
                if (dialog == null) {
                    JFrame frame = (JFrame) SwingUtilities.getAncestorOfClass(JFrame.class, fileChooser);
                    if (frame != null) {
                        frame.setIconImage(appIcon);
                    }
                } else {
                    dialog.setIconImage(appIcon);
                }
            } catch (Exception e) {
                // Ignore
            }
        }
    }

    public static java.io.File chooseFile(FileChooserDescriptor descriptor, Project project, java.io.File toSelect) {
        return chooseFile(descriptor, (Component) null, toSelect);
    }

    public static java.io.File chooseFile(FileChooserDescriptor descriptor, Component parent, java.io.File toSelect) {
        JFileChooser fileChooser = new JFileChooser() {
            @Override
            protected JDialog createDialog(Component parent) throws HeadlessException {
                JDialog dialog = super.createDialog(parent);
                if (appIcon != null) {
                    dialog.setIconImage(appIcon);
                }
                return dialog;
            }
        };

        if (toSelect != null) {
            fileChooser.setSelectedFile(toSelect);
        }

        if (descriptor.getTitle() != null) {
            fileChooser.setDialogTitle(descriptor.getTitle());
        }

        if (descriptor.isChooseFolders() && !descriptor.isChooseFiles()) {
            fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        } else if (descriptor.isChooseFiles() && !descriptor.isChooseFolders()) {
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        } else {
            fileChooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        }

        fileChooser.setMultiSelectionEnabled(descriptor.isChooseMultiple());

        int result = fileChooser.showOpenDialog(parent);
        if (result == JFileChooser.APPROVE_OPTION) {
            return fileChooser.getSelectedFile();
        }
        return null;
    }

    public static java.io.File[] chooseFiles(FileChooserDescriptor descriptor, Project project, java.io.File toSelect) {
        JFileChooser fileChooser = new JFileChooser() {
            @Override
            protected JDialog createDialog(Component parent) throws HeadlessException {
                JDialog dialog = super.createDialog(parent);
                if (appIcon != null) {
                    dialog.setIconImage(appIcon);
                }
                return dialog;
            }
        };
        if (toSelect != null) {
            fileChooser.setSelectedFile(toSelect);
        }
        fileChooser.setMultiSelectionEnabled(true);

        int result = fileChooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            return fileChooser.getSelectedFiles();
        }
        return new java.io.File[0];
    }
}
