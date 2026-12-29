package view;
import java.awt.*;
import javax.swing.*;

/** Wireframe-to-Swing exercise scaffold, not a finished interface. */
class TemplatePanel extends JPanel {
    TemplatePanel(String title, String instructions) {
        super(new BorderLayout(12, 16));
        setBackground(AgentHiveTheme.CANVAS);
        setBorder(BorderFactory.createEmptyBorder(25,25,25,25));
        JLabel heading = new JLabel(title);
        heading.setFont(new Font("SansSerif", Font.BOLD, 26));
        add(heading, BorderLayout.NORTH);
        JTextArea work = new JTextArea(instructions);
        work.setFont(new Font("SansSerif", Font.PLAIN, 15));
        work.setEditable(false);
        work.setLineWrap(true);
        work.setWrapStyleWord(true);
        work.setBorder(BorderFactory.createEmptyBorder(18,18,18,18));
        add(new JScrollPane(work), BorderLayout.CENTER);
    }
}
