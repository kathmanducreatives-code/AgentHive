
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ExecutionHistoryPanel extends JPanel {

    public ExecutionHistoryPanel() {

        // Main panel
        setLayout(new BorderLayout(15, 20));
        setBackground(AgentHiveTheme.CANVAS);

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        JLabel heading = new JLabel("Execution History");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));

        header.add(heading);
        header.add(new JLabel(
            "Review completed and failed task executions."
        ));

        // Statistics panel
        JPanel statsPanel = new JPanel(
            new GridLayout(1, 3, 15, 10)
        );

        statsPanel.setOpaque(false);

        statsPanel.add(createStatCard("Total Executions", "3"));
        statsPanel.add(createStatCard("Successful", "2"));
        statsPanel.add(createStatCard("Failed", "1"));

        // Top section
        JPanel topSection = new JPanel(
            new BorderLayout(10, 20)
        );

        topSection.setOpaque(false);
        topSection.add(header, BorderLayout.NORTH);
        topSection.add(statsPanel, BorderLayout.CENTER);

        add(topSection, BorderLayout.NORTH);

        // Table columns
        String[] columns = {
            "Record ID",
            "Task Title",
            "Agent",
            "Outcome",
            "Execution Time"
        };

        // Temporary demonstration records
        Object[][] rows = {

            {"H001", "Collect Market Evidence",
                "ECHO", "Completed", "10:20 AM"},

            {"H002", "Review Weekly Signals",
                "VEGA", "Completed", "11:05 AM"},

            {"H003", "Refresh Lead Records",
                "NOVA", "Failed", "11:30 AM"}
        };

        // Read-only table
        DefaultTableModel tableModel =
            new DefaultTableModel(rows, columns) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        JTable historyTable = new JTable(tableModel);

        historyTable.setRowHeight(38);
        historyTable.setFillsViewportHeight(true);

        historyTable.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );

        JScrollPane scrollPane =
            new JScrollPane(historyTable);

        add(scrollPane, BorderLayout.CENTER);

        // Footer information
        JLabel footer = new JLabel(
            "Execution records are read-only."
        );

        footer.setForeground(AgentHiveTheme.MUTED_TEXT);

        add(footer, BorderLayout.SOUTH);
    }

    // Reusable statistics card
    private JPanel createStatCard(String title, String value) {

        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(AgentHiveTheme.MUTED_TEXT);

        JLabel valueLabel = new JLabel(value);

        valueLabel.setFont(
            new Font("SansSerif", Font.BOLD, 28)
        );

        card.add(titleLabel);
        card.add(valueLabel);

        return card;
    }
}
