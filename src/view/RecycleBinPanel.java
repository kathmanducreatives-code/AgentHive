
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RecycleBinPanel extends JPanel {

    public RecycleBinPanel() {

        // Main panel
        setLayout(new BorderLayout(15, 20));
        setBackground(AgentHiveTheme.CANVAS);

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        JLabel heading = new JLabel("Recycle Bin");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));

        header.add(heading);
        header.add(new JLabel(
            "Review and restore recently deleted missions."
        ));

        // Statistics card
        JPanel statsCard = new JPanel(new GridLayout(2, 1));
        statsCard.setBackground(Color.WHITE);

        statsCard.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        JLabel countLabel = new JLabel("Deleted Missions");
        JLabel countValue = new JLabel("2");

        countValue.setFont(
            new Font("SansSerif", Font.BOLD, 28)
        );

        statsCard.add(countLabel);
        statsCard.add(countValue);

        // Top section
        JPanel topSection = new JPanel(
            new BorderLayout(10, 20)
        );

        topSection.setOpaque(false);

        topSection.add(header, BorderLayout.NORTH);
        topSection.add(statsCard, BorderLayout.CENTER);

        add(topSection, BorderLayout.NORTH);

        // Table columns
        String[] columns = {
            "Mission ID",
            "Mission Title",
            "Priority",
            "Deleted Date"
        };

        // Temporary demonstration records
        Object[][] rows = {

            {"M004", "New Market Campaign",
                "High", "27 Dec 2026"},

            {"M005", "Partner Discovery",
                "Medium", "26 Dec 2026"}
        };

        // Read-only table model
        DefaultTableModel tableModel =
            new DefaultTableModel(rows, columns) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        JTable recycleTable = new JTable(tableModel);

        recycleTable.setRowHeight(38);
        recycleTable.setFillsViewportHeight(true);

        recycleTable.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );

        add(
            new JScrollPane(recycleTable),
            BorderLayout.CENTER
        );

        // Bottom section
        JPanel bottomSection = new JPanel(
            new BorderLayout(10, 10)
        );

        bottomSection.setOpaque(false);

        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        actions.setOpaque(false);

        JButton restoreButton = new JButton("Restore Latest");
        JButton backButton = new JButton("Back to Missions");

        // Enable when controllers are connected
        restoreButton.setEnabled(false);
        backButton.setEnabled(false);

        actions.add(restoreButton);
        actions.add(backButton);

        bottomSection.add(actions, BorderLayout.NORTH);

        JLabel information = new JLabel(
            "The most recently deleted mission is restored first."
        );

        information.setForeground(AgentHiveTheme.MUTED_TEXT);

        bottomSection.add(information, BorderLayout.SOUTH);

        add(bottomSection, BorderLayout.SOUTH);
    }
}
