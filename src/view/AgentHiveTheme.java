package view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.UIManager;
import java.awt.Color;

public final class AgentHiveTheme {
    public static final String NAME = "AgentHive";
    public static final String SUBTITLE = "Multi-Agent Mission Control System";
    public static final String WINDOW_TITLE = NAME + " — " + SUBTITLE;

    static final Color MIDNIGHT = new Color(0x131318);
    static final Color HONEY = new Color(0xF5B942);
    static final Color CANVAS = new Color(0xF7F5F0);
    static final Color BORDER = new Color(0xDDD8CD);
    static final Color MUTED_TEXT = new Color(0x605C54);
    private static final Color SIDEBAR_CONTROL = new Color(0x25252D);
    private static final Color SIDEBAR_BORDER = new Color(0x46454C);
    private static final Color LIGHT_HONEY = new Color(0xF9D987);

    private AgentHiveTheme() { }

    public static void install() {
        UIManager.put("Panel.background", CANVAS);
        UIManager.put("Label.foreground", MIDNIGHT);
        UIManager.put("Table.selectionBackground", LIGHT_HONEY);
        UIManager.put("Table.selectionForeground", MIDNIGHT);
        UIManager.put("List.selectionBackground", LIGHT_HONEY);
        UIManager.put("List.selectionForeground", MIDNIGHT);
        UIManager.put("ComboBox.selectionBackground", LIGHT_HONEY);
        UIManager.put("ComboBox.selectionForeground", MIDNIGHT);
        UIManager.put("ProgressBar.foreground", HONEY);
        UIManager.put("ProgressBar.selectionForeground", MIDNIGHT);
        UIManager.put("ProgressBar.selectionBackground", MIDNIGHT);
    }

    static void styleSidebarButton(JButton button) {
        button.setBackground(SIDEBAR_CONTROL);
        button.setForeground(Color.WHITE);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(SIDEBAR_BORDER),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
    }
}
