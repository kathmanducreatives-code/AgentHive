
package view;

import javax.swing.*;
import java.awt.*;

public class AnalyticsPanel extends JPanel {

    public AnalyticsPanel() {

        // Main panel configuration
        setLayout(new BorderLayout(15, 20));
        setBackground(AgentHiveTheme.CANVAS);

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        JLabel heading = new JLabel("Analytics");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));

        header.add(heading);
        header.add(new JLabel(
            "Monitor workforce performance and task execution."
        ));

        add(header, BorderLayout.NORTH);

        // Main content
        JPanel content = new JPanel();
        content.setLayout(
            new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        content.setOpaque(false);

        // Temporary demonstration statistics
        int totalTasks = 5;
        int completedTasks = 1;
        int pendingTasks = 4;

        int completionRate = totalTasks == 0 ? 0 :
            (int) ((completedTasks * 100.0) / totalTasks);

        // Summary cards
        JPanel statsPanel = new JPanel(
            new GridLayout(1, 4, 15, 10)
        );

        statsPanel.setOpaque(false);

        statsPanel.add(createStatCard(
            "Total Tasks", String.valueOf(totalTasks)
        ));

        statsPanel.add(createStatCard(
            "Completed", String.valueOf(completedTasks)
        ));

        statsPanel.add(createStatCard(
            "Pending", String.valueOf(pendingTasks)
        ));

        statsPanel.add(createStatCard(
            "Completion Rate", completionRate + "%"
        ));

        statsPanel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 110)
        );

        content.add(statsPanel);
        content.add(Box.createVerticalStrut(20));

        // Overall progress card
        JPanel progressCard = new JPanel(
            new BorderLayout(15, 15)
        );

        progressCard.setBackground(Color.WHITE);

        progressCard.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel progressHeading = new JLabel("Task Completion");

        progressHeading.setFont(
            new Font("SansSerif", Font.BOLD, 18)
        );

        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(completionRate);
        progressBar.setStringPainted(true);
        progressBar.setForeground(AgentHiveTheme.HONEY);

        progressBar.setPreferredSize(
            new Dimension(400, 30)
        );

        progressCard.add(
            progressHeading, BorderLayout.NORTH
        );

        progressCard.add(
            progressBar, BorderLayout.CENTER
        );

        progressCard.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 130)
        );

        content.add(progressCard);
        content.add(Box.createVerticalStrut(20));

        // Agent performance card
        JPanel performanceCard = new JPanel(
            new BorderLayout(10, 20)
        );

        performanceCard.setBackground(Color.WHITE);

        performanceCard.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel performanceHeading =
            new JLabel("Completed Tasks by Agent");

        performanceHeading.setFont(
            new Font("SansSerif", Font.BOLD, 18)
        );

        performanceCard.add(
            performanceHeading, BorderLayout.NORTH
        );

        // Temporary performance data
        String[] agentNames = {
            "VEGA", "NOVA", "ECHO", "PIXEL", "PULSE"
        };

        int[] completedCounts = {0, 0, 1, 0, 0};

        JPanel agentBars = new JPanel(
            new GridLayout(agentNames.length, 1, 10, 15)
        );

        agentBars.setOpaque(false);

        for (int i = 0; i < agentNames.length; i++) {

            agentBars.add(createAgentBar(
                agentNames[i],
                completedCounts[i],
                completedTasks
            ));
        }

        performanceCard.add(
            agentBars, BorderLayout.CENTER
        );

        content.add(performanceCard);
        content.add(Box.createVerticalGlue());

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(
            AgentHiveTheme.CANVAS
        );

        add(scrollPane, BorderLayout.CENTER);
    }

    // Reusable statistics card
    private JPanel createStatCard(String title, String value) {

        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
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

    // Reusable agent performance bar
    private JPanel createAgentBar(
            String name, int completed, int total) {

        JPanel row = new JPanel(
            new BorderLayout(15, 5)
        );

        row.setOpaque(false);

        JLabel nameLabel = new JLabel(name);
        nameLabel.setPreferredSize(new Dimension(80, 25));

        JProgressBar bar = new JProgressBar(
            0, Math.max(1, total)
        );

        bar.setValue(completed);
        bar.setForeground(AgentHiveTheme.HONEY);

        JLabel countLabel =
            new JLabel(String.valueOf(completed));

        row.add(nameLabel, BorderLayout.WEST);
        row.add(bar, BorderLayout.CENTER);
        row.add(countLabel, BorderLayout.EAST);

        return row;
    }
}
