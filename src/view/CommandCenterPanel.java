
package view;

import model.Agent;
import model.AgentRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CommandCenterPanel extends JPanel {

    private final AgentRepository repository;
    private DefaultTableModel tableModel;
    private JLabel totalAgentsValue;
    private final JLabel activeMissionsValue;
    private final JLabel pendingTasksValue;
    private final JLabel completionRateValue;

    public CommandCenterPanel(AgentRepository repository) {

        this.repository = repository;

        // Main panel configuration
        setLayout(new BorderLayout(15, 25));
        setBackground(AgentHiveTheme.CANVAS);

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Page header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        JLabel heading = new JLabel("Command Center");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitle = new JLabel(
            "Manage your agents, missions and tasks."
        );

        subtitle.setForeground(AgentHiveTheme.MUTED_TEXT);

        header.add(heading);
        header.add(subtitle);

        // Dashboard statistics
        JPanel statsPanel = new JPanel(
            new GridLayout(1, 4, 15, 10)
        );

        statsPanel.setOpaque(false);

        totalAgentsValue = new JLabel(
            String.valueOf(repository.getTotalAgents())
        );

        statsPanel.add(createStatCard(
            "Total Agents", totalAgentsValue
        ));

        activeMissionsValue = new JLabel("0");
        statsPanel.add(createStatCard("Active Missions", activeMissionsValue));

        pendingTasksValue = new JLabel("0");
        statsPanel.add(createStatCard("Pending Tasks", pendingTasksValue));

        completionRateValue = new JLabel("0%");
        statsPanel.add(createStatCard("Completion Rate", completionRateValue));

        // Combine header and statistics
        JPanel topSection = new JPanel(
            new BorderLayout(10, 25)
        );

        topSection.setOpaque(false);

        topSection.add(header, BorderLayout.NORTH);
        topSection.add(statsPanel, BorderLayout.CENTER);

        add(topSection, BorderLayout.NORTH);

        // Registered agents container
        JPanel tableCard = new JPanel(
            new BorderLayout(10, 15)
        );

        tableCard.setBackground(Color.WHITE);

        tableCard.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel tableHeading = new JLabel("Registered Agents");

        tableHeading.setFont(
            new Font("SansSerif", Font.BOLD, 18)
        );

        tableCard.add(tableHeading, BorderLayout.NORTH);

        // Table columns
        String[] columns = {
            "Agent ID",
            "Agent Name",
            "Specialization",
            "Status"
        };

        // Read-only table model
        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Create agent table
        JTable agentTable = new JTable(tableModel);

        agentTable.setRowHeight(38);

        agentTable.setFont(
            new Font("SansSerif", Font.PLAIN, 13)
        );

        agentTable.setFillsViewportHeight(true);

        agentTable.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );

        agentTable.setShowVerticalLines(false);

        agentTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(agentTable);

        scrollPane.setBorder(
            BorderFactory.createLineBorder(
                AgentHiveTheme.BORDER
            )
        );

        tableCard.add(scrollPane, BorderLayout.CENTER);

        add(tableCard, BorderLayout.CENTER);

        // Load data from repository
        refreshDashboard();
    }

    // Refresh dashboard using the current repository
    public void refreshDashboard() {

        // Update agent count
        totalAgentsValue.setText(
            String.valueOf(repository.getTotalAgents())
        );

        // Remove old table rows
        tableModel.setRowCount(0);

        // Retrieve agents from ArrayList
        for (Agent agent : repository.getAllAgents()) {

            tableModel.addRow(new Object[] {

                agent.getAgentId(),
                agent.getName(),
                agent.getSpecialization(),
                agent.getStatus()

            });
        }
    }

    public void setActiveMissionCount(int count) {
        activeMissionsValue.setText(String.valueOf(count));
    }

    public void setTaskStatistics(int pendingTasks, int completionPercent) {
        pendingTasksValue.setText(String.valueOf(pendingTasks));
        completionRateValue.setText(completionPercent + "%");
    }

    // Reusable dashboard statistics card
    private JPanel createStatCard(
            String title, JLabel valueLabel) {

        JPanel card = new JPanel(new GridLayout(2, 1));

        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(
                    AgentHiveTheme.BORDER
                ),

                BorderFactory.createEmptyBorder(
                    18, 20, 18, 20
                )
            )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
            new Font("SansSerif", Font.PLAIN, 13)
        );

        titleLabel.setForeground(
            AgentHiveTheme.MUTED_TEXT
        );

        valueLabel.setFont(
            new Font("SansSerif", Font.BOLD, 28)
        );

        valueLabel.setForeground(
            AgentHiveTheme.MIDNIGHT
        );

        card.add(titleLabel);
        card.add(valueLabel);

        return card;
    }
}
