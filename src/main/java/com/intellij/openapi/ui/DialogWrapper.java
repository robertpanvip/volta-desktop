package com.intellij.openapi.ui;

import com.intellij.openapi.project.Project;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

public abstract class DialogWrapper {
    private JDialog myDialog;
    private Component myParentComponent;
    private Project myProject;
    private String myTitle;
    private boolean myModal = true;
    private boolean myInitialized = false;
    private static Image appIcon;

    static {
        try {
            java.net.URL iconUrl = DialogWrapper.class.getResource("/icons/node.svg");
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

    protected DialogWrapper(Component parentComponent) {
        this.myParentComponent = parentComponent;
    }

    protected DialogWrapper(Component parentComponent, boolean canBeParent) {
        this.myParentComponent = parentComponent;
    }

    protected DialogWrapper(Project project) {
        this.myProject = project;
    }

    protected DialogWrapper(Project project, boolean canBeParent) {
        this.myProject = project;
    }

    protected DialogWrapper(Project project, Component parentComponent) {
        this.myProject = project;
        this.myParentComponent = parentComponent;
    }

    public void setTitle(String title) {
        this.myTitle = title;
        if (myDialog != null) {
            myDialog.setTitle(title);
        }
    }

    public String getTitle() {
        return myTitle;
    }

    public void setModal(boolean modal) {
        this.myModal = modal;
    }

    public boolean isModal() {
        return myModal;
    }

    protected void init() {
        if (myInitialized) return;

        JFrame parentFrame = null;
        if (myParentComponent != null) {
            Window window = SwingUtilities.getWindowAncestor(myParentComponent);
            if (window instanceof JFrame) {
                parentFrame = (JFrame) window;
            }
        }

        if (parentFrame == null) {
            parentFrame = new JFrame();
        }

        myDialog = new JDialog(parentFrame, myTitle, myModal);
        myDialog.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        
        if (appIcon != null) {
            myDialog.setIconImage(appIcon);
        }

        JPanel contentPanel = new JPanel(new BorderLayout());
        JComponent centerPanel = createCenterPanel();
        if (centerPanel != null) {
            contentPanel.add(centerPanel, BorderLayout.CENTER);
        }

        JPanel buttonPanel = createButtonsPanel();
        if (buttonPanel != null) {
            contentPanel.add(buttonPanel, BorderLayout.SOUTH);
        }

        myDialog.setContentPane(contentPanel);
        myDialog.pack();
        myDialog.setLocationRelativeTo(myParentComponent);

        myDialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                dispose();
            }
        });

        myInitialized = true;
    }

    protected JPanel createButtonsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton okButton = new JButton("OK");
        okButton.addActionListener(e -> close(0));

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> close(1));

        panel.add(okButton);
        panel.add(cancelButton);

        return panel;
    }

    protected abstract JComponent createCenterPanel();

    public void show() {
        if (!myInitialized) {
            init();
        }
        myDialog.setVisible(true);
    }

    public void close(int exitCode) {
        if (myDialog != null) {
            myDialog.dispose();
        }
    }

    public void dispose() {
        if (myDialog != null) {
            myDialog.dispose();
        }
    }

    public boolean isShowing() {
        return myDialog != null && myDialog.isShowing();
    }

    public JDialog getDialog() {
        return myDialog;
    }
}
