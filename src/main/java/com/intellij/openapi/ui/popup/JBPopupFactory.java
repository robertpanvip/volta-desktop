package com.intellij.openapi.ui.popup;

import com.intellij.openapi.actionSystem.*;
import com.intellij.openapi.actionSystem.impl.SimpleDataContext;
import com.intellij.openapi.project.Project;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.ScrollBarUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;
import java.util.function.Consumer;
import java.util.concurrent.atomic.AtomicReference;

public abstract class JBPopupFactory {
    private static final AtomicReference<JBPopupFactory> INSTANCE = new AtomicReference<>();

    protected JBPopupFactory() {
    }

    public static JBPopupFactory getInstance() {
        if (INSTANCE.get() == null) {
            synchronized (JBPopupFactory.class) {
                if (INSTANCE.get() == null) {
                    INSTANCE.set(new DefaultJBPopupFactory());
                }
            }
        }
        return INSTANCE.get();
    }

    public abstract PopupChooserBuilder createPopupChooserBuilder(List<?> items);

    public abstract JBPopup createActionGroupPopup(
            String title,
            ActionGroup actionGroup,
            DataContext dataContext,
            ActionSelectionAid aid,
            boolean showNumbers
    );

    public JBPopup createActionGroupPopup(
            String title,
            ActionGroup actionGroup,
            DataContext dataContext,
            JBPopupFactory.ActionSelectionAid aid,
            boolean showNumbers,
            boolean showDisabledActions,
            boolean honorActionMnemonics,
            Runnable disposeCallback,
            int maxRowCount
    ) {
        return createActionGroupPopup(title, actionGroup, dataContext, aid, showNumbers);
    }

    public JBPopup createActionGroupPopup(
            String title,
            ActionGroup actionGroup,
            DataContext dataContext,
            JBPopupFactory.ActionSelectionAid aid,
            boolean showNumbers,
            boolean showDisabledActions,
            boolean honorActionMnemonics,
            Runnable disposeCallback,
            int maxRowCount,
            boolean autoSelectionEnabled
    ) {
        return createActionGroupPopup(title, actionGroup, dataContext, aid, showNumbers);
    }

    public enum ActionSelectionAid {
        SPEEDSEARCH,
        ALPHA_NUMBERING,
        MNEMONICS,
        NONE
    }

    public static class DefaultJBPopupFactory extends JBPopupFactory {

        @Override
        public PopupChooserBuilder createPopupChooserBuilder(List<?> items) {
            return new DefaultPopupChooserBuilder(items);
        }

        @Override
        public JBPopup createActionGroupPopup(
                String title,
                ActionGroup actionGroup,
                DataContext dataContext,
                ActionSelectionAid aid,
                boolean showNumbers
        ) {
            return new DefaultJBPopup(title, actionGroup, dataContext);
        }
    }

    public static class DefaultJBPopup implements JBPopup {
        private final String title;
        private final ActionGroup actionGroup;
        private final DataContext dataContext;
        private JPopupMenu popupMenu;

        public DefaultJBPopup(String title, ActionGroup actionGroup, DataContext dataContext) {
            this.title = title;
            this.actionGroup = actionGroup;
            this.dataContext = dataContext;
            buildPopup();
        }

        private void buildPopup() {
            popupMenu = new JPopupMenu();
            AnAction[] children = actionGroup.getChildren(null);

            for (AnAction child : children) {
                if (child instanceof DefaultActionGroup.Separator) {
                    popupMenu.addSeparator();
                } else {
                    JMenuItem menuItem = new JMenuItem(child.getText());
                    menuItem.setIcon(child.getIcon());
                    menuItem.addActionListener(e -> {
                        AnActionEvent event = new AnActionEvent(dataContext);
                        child.actionPerformed(event);
                    });
                    popupMenu.add(menuItem);
                }
            }
        }

        @Override
        public void show(Component component) {
            popupMenu.show(component, 0, -popupMenu.getPreferredSize().height);
        }

        @Override
        public void show(Component component, int x, int y) {
            popupMenu.show(component, x, y);
        }

        @Override
        public void showUnderneathOf(Component component) {
            popupMenu.show(component, 0, component.getHeight());
        }

        @Override
        public void showInCenterOf(Component component) {
            Dimension size = popupMenu.getPreferredSize();
            popupMenu.show(component,
                    (component.getWidth() - size.width) / 2,
                    (component.getHeight() - size.height) / 2);
        }

        @Override
        public void setLocation(Point location) {
        }

        @Override
        public void setSize(Dimension size) {
        }

        @Override
        public boolean isVisible() {
            return popupMenu.isVisible();
        }

        @Override
        public void cancel() {
            popupMenu.setVisible(false);
        }

        @Override
        public void dispose() {
            popupMenu.removeAll();
        }

        @Override
        public boolean isDisposed() {
            return false;
        }

        @Override
        public void setCaption(String title) {
        }

        @Override
        public void addListener(JBPopupListener listener) {
        }

        @Override
        public void removeListener(JBPopupListener listener) {
        }
    }

    public static class DefaultPopupChooserBuilder implements PopupChooserBuilder {
        private final List<?> items;
        private String title = "";
        private javax.swing.ListCellRenderer<?> renderer;
        private Consumer<? super String> callback;
        private JComponent settingButton;

        public DefaultPopupChooserBuilder(List<?> items) {
            this.items = items;
        }

        @Override
        public PopupChooserBuilder setTitle(String title) {
            this.title = title;
            return this;
        }

        @Override
        public PopupChooserBuilder setRenderer(javax.swing.ListCellRenderer<?> renderer) {
            this.renderer = renderer;
            return this;
        }

        @Override
        public PopupChooserBuilder setSettingButton(JComponent button) {
            this.settingButton = button;
            return this;
        }

        @Override
        public PopupChooserBuilder setItemChosenCallback(Consumer<? super String> callback) {
            this.callback = callback;
            return this;
        }

        @Override
        public JBPopup createPopup() {
            return new ChooserPopup(items, renderer, callback, settingButton);
        }
    }

    private static class RoundedBorder implements Border {
        private final int radius;
        private final Color borderColor;
        private final Insets insets;

        public RoundedBorder(int radius, Color borderColor) {
            this.radius = radius;
            this.borderColor = borderColor;
            this.insets = new Insets(radius, radius, radius, radius);
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(borderColor);
            g2d.draw(new RoundRectangle2D.Double(x + 0.5, y + 0.5, width - 1, height - 1, radius, radius));
            g2d.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return insets;
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }
    }

    private static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color backgroundColor;
        private final Color borderColor;

        public RoundedPanel(int radius, Color backgroundColor, Color borderColor) {
            this.radius = radius;
            this.backgroundColor = backgroundColor;
            this.borderColor = borderColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int width = getWidth();
            int height = getHeight();
            
            g2d.setColor(backgroundColor);
            g2d.fill(new RoundRectangle2D.Double(0, 0, width, height, radius, radius));
            
            g2d.setColor(borderColor);
            g2d.setStroke(new BasicStroke(1));
            g2d.draw(new RoundRectangle2D.Double(0.5, 0.5, width - 1, height - 1, radius, radius));
            
            g2d.dispose();
        }
    }

    private static class ModernListCellRenderer extends DefaultListCellRenderer {
        private static final Color SELECTED_BG = new Color(0xE8F5E9);
        private static final Color SELECTED_FG = new Color(0x2E7D32);
        private static final Color HOVER_BG = new Color(0xF5F5F5);
        private static final Color NORMAL_FG = new Color(0x333333);

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            
            label.setOpaque(true);
            label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            label.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
            
            if (isSelected) {
                label.setBackground(SELECTED_BG);
                label.setForeground(SELECTED_FG);
            } else {
                label.setBackground(Color.WHITE);
                label.setForeground(NORMAL_FG);
            }
            
            return label;
        }
    }

    private static class ModernScrollBarUI extends BasicScrollBarUI {
        private static final Color TRACK_COLOR = new Color(0xF5F5F5);
        private static final Color THUMB_COLOR = new Color(0xC8C8C8);

        @Override
        protected void configureScrollBarColors() {
            trackColor = TRACK_COLOR;
            thumbColor = THUMB_COLOR;
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return createZeroButton();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return createZeroButton();
        }

        private JButton createZeroButton() {
            JButton button = new JButton();
            button.setPreferredSize(new Dimension(0, 0));
            button.setMinimumSize(new Dimension(0, 0));
            button.setMaximumSize(new Dimension(0, 0));
            return button;
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            g2d.setColor(THUMB_COLOR);
            int x = thumbBounds.x + 2;
            int y = thumbBounds.y + 2;
            int w = thumbBounds.width - 4;
            int h = thumbBounds.height - 4;
            
            g2d.fill(new RoundRectangle2D.Double(x, y, w, h, 4, 4));
            g2d.dispose();
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            g.setColor(TRACK_COLOR);
            g.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
        }
    }

    public static class ChooserPopup implements JBPopup {
        private final JWindow window;
        private final List<?> items;
        private final Consumer<? super String> callback;
        private final JComponent settingButton;
        private boolean disposed = false;

        @SuppressWarnings("unchecked")
        public ChooserPopup(List<?> items, javax.swing.ListCellRenderer<?> renderer, Consumer<? super String> callback, JComponent settingButton) {
            this.items = items;
            this.callback = callback;
            this.settingButton = settingButton;

            window = new JWindow();
            window.setBackground(new Color(0, 0, 0, 0));

            int borderRadius = 12;
            Color backgroundColor = Color.WHITE;
            Color borderColor = new Color(0xE0E0E0);

            RoundedPanel contentPanel = new RoundedPanel(borderRadius, backgroundColor, borderColor);
            contentPanel.setLayout(new BorderLayout());
            contentPanel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setOpaque(false);

            if (settingButton != null) {
                settingButton.setOpaque(false);
                if (settingButton instanceof JPanel) {
                    ((JPanel) settingButton).setOpaque(false);
                    Component[] comps = ((JPanel) settingButton).getComponents();
                    for (Component comp : comps) {
                        if (comp instanceof JComponent) {
                            ((JComponent) comp).setOpaque(false);
                        }
                    }
                }
                JPanel buttonWrapper = new JPanel(new BorderLayout());
                buttonWrapper.setOpaque(false);
                buttonWrapper.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
                buttonWrapper.add(settingButton, BorderLayout.CENTER);
                mainPanel.add(buttonWrapper, BorderLayout.NORTH);
                
                JSeparator separator = new JSeparator();
                separator.setForeground(new Color(0xE8E8E8));
                mainPanel.add(separator, BorderLayout.CENTER);
            }

            JPanel listPanel = new JPanel(new BorderLayout());
            listPanel.setOpaque(false);

            JList<Object> list = new JList<>(items.toArray());
            if (renderer != null) {
                list.setCellRenderer((javax.swing.ListCellRenderer<Object>) renderer);
            } else {
                list.setCellRenderer(new ModernListCellRenderer());
            }
            list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            list.setVisibleRowCount(Math.min(10, items.size()));
            list.setOpaque(false);
            list.setBackground(new Color(0, 0, 0, 0));
            list.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

            list.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 1) {
                        int index = list.locationToIndex(e.getPoint());
                        if (index >= 0) {
                            Object selected = list.getModel().getElementAt(index);
                            if (selected != null && ChooserPopup.this.callback != null) {
                                ChooserPopup.this.callback.accept(String.valueOf(selected));
                            }
                            cancel();
                        }
                    }
                }
            });

            list.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        Object selected = list.getSelectedValue();
                        if (selected != null && ChooserPopup.this.callback != null) {
                            ChooserPopup.this.callback.accept(String.valueOf(selected));
                        }
                        cancel();
                    } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                        cancel();
                    }
                }
            });

            JScrollPane scrollPane = new JScrollPane(list);
            scrollPane.setPreferredSize(new Dimension(350, Math.min(300, items.size() * 32 + 8)));
            scrollPane.setOpaque(false);
            scrollPane.getViewport().setOpaque(false);
            scrollPane.setBorder(BorderFactory.createEmptyBorder());
            scrollPane.setViewportBorder(BorderFactory.createEmptyBorder());
            
            JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
            verticalScrollBar.setUI(new ModernScrollBarUI());
            verticalScrollBar.setPreferredSize(new Dimension(10, 0));
            
            JScrollBar horizontalScrollBar = scrollPane.getHorizontalScrollBar();
            horizontalScrollBar.setUI(new ModernScrollBarUI());
            horizontalScrollBar.setPreferredSize(new Dimension(0, 10));

            listPanel.add(scrollPane, BorderLayout.CENTER);
            mainPanel.add(listPanel, BorderLayout.CENTER);

            contentPanel.add(mainPanel, BorderLayout.CENTER);
            window.setContentPane(contentPanel);

            window.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    if (!window.getBounds().contains(e.getPoint())) {
                        cancel();
                    }
                }
            });

            KeyboardFocusManager.getCurrentKeyboardFocusManager().addPropertyChangeListener("focusOwner", evt -> {
                if (!disposed && window.isVisible()) {
                    Component focusOwner = (Component) evt.getNewValue();
                    if (focusOwner != null && !SwingUtilities.isDescendingFrom(focusOwner, window)) {
                        cancel();
                    }
                }
            });
        }

        @Override
        public void show(Component component) {
            showAbove(component);
        }

        @Override
        public void show(Component component, int x, int y) {
            Point location = component.getLocationOnScreen();
            window.setLocation(location.x + x, location.y + y);
            window.pack();
            window.setVisible(true);
            window.toFront();
        }

        @Override
        public void showUnderneathOf(Component component) {
            try {
                System.out.println("Showing popup underneath: " + component);
                Point location = component.getLocationOnScreen();
                System.out.println("Component location: " + location + ", size: " + component.getSize());
                window.setLocation(location.x, location.y + component.getHeight());
                window.pack();
                System.out.println("Window size after pack: " + window.getSize());
                window.setVisible(true);
                window.toFront();
                System.out.println("Popup shown");
            } catch (Exception e) {
                System.err.println("Failed to show popup: " + e.getMessage());
                e.printStackTrace();
            }
        }

        public void showAbove(Component component) {
            try {
                System.out.println("Showing popup above: " + component);
                Point location = component.getLocationOnScreen();
                window.pack();
                Dimension popupSize = window.getSize();
                System.out.println("Component location: " + location + ", size: " + component.getSize());
                System.out.println("Popup size: " + popupSize);
                int y = location.y - popupSize.height;
                if (y < 0) {
                    y = location.y + component.getHeight();
                }
                window.setLocation(location.x, y);
                window.setVisible(true);
                window.toFront();
                System.out.println("Popup shown at (" + location.x + ", " + y + ")");
            } catch (Exception e) {
                System.err.println("Failed to show popup: " + e.getMessage());
                e.printStackTrace();
            }
        }

        @Override
        public void showInCenterOf(Component component) {
            Dimension size = window.getPreferredSize();
            Point location = component.getLocationOnScreen();
            window.setLocation(
                    location.x + (component.getWidth() - size.width) / 2,
                    location.y + (component.getHeight() - size.height) / 2);
            window.pack();
            window.setVisible(true);
            window.toFront();
        }

        @Override
        public void setLocation(Point location) {
            window.setLocation(location);
        }

        @Override
        public void setSize(Dimension size) {
            window.setSize(size);
        }

        @Override
        public boolean isVisible() {
            return window.isVisible();
        }

        @Override
        public void cancel() {
            window.setVisible(false);
        }

        @Override
        public void dispose() {
            disposed = true;
            window.dispose();
        }

        @Override
        public boolean isDisposed() {
            return disposed;
        }

        @Override
        public void setCaption(String title) {
        }

        @Override
        public void addListener(JBPopupListener listener) {
        }

        @Override
        public void removeListener(JBPopupListener listener) {
        }
    }

    public interface PopupChooserBuilder {
        PopupChooserBuilder setTitle(String title);

        PopupChooserBuilder setRenderer(javax.swing.ListCellRenderer<?> renderer);

        PopupChooserBuilder setSettingButton(JComponent button);

        PopupChooserBuilder setItemChosenCallback(Consumer<? super String> callback);

        JBPopup createPopup();
    }

    public interface JBPopup {
        void show(Component component);

        void show(Component component, int x, int y);

        void showUnderneathOf(Component component);

        void showInCenterOf(Component component);

        void setLocation(Point location);

        void setSize(Dimension size);

        boolean isVisible();

        void cancel();

        void dispose();

        boolean isDisposed();

        void setCaption(String title);

        void addListener(JBPopupListener listener);

        void removeListener(JBPopupListener listener);
    }

    public interface JBPopupListener {
        void beforeShown(LightweightWindowEvent event);

        void onClosed(LightweightWindowEvent event);
    }

    public static class LightweightWindowEvent {
        private final JBPopup popup;

        public LightweightWindowEvent(JBPopup popup) {
            this.popup = popup;
        }

        public JBPopup getPopup() {
            return popup;
        }
    }

    public interface ListCellRenderer<T> extends javax.swing.ListCellRenderer<T> {
    }
}
