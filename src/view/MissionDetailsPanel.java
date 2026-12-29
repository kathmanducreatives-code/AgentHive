
package view;

import model.Mission;
import model.Task;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class MissionDetailsPanel extends JPanel {
    private final JLabel missionHeading;
    private final JTextArea objective;
    private final JLabel priority;
    private final JLabel status;
    private final JLabel date;
    private final JButton editMissionButton;
    private final JButton addTaskButton;
    private final JProgressBar progressBar;
    private final DefaultTableModel taskTableModel;
    private String missionId;

    public MissionDetailsPanel(Runnable onBack, Consumer<String> onEdit, Consumer<String> onAddTask) {

        // Main panel
        setLayout(new BorderLayout(15, 20));
        setBackground(AgentHiveTheme.CANVAS);

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Page heading
        JLabel heading = new JLabel("Mission Details");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        header.add(heading);
        missionHeading = new JLabel();
        header.add(missionHeading);

        add(header, BorderLayout.NORTH);

        // Main content container
        JPanel content = new JPanel(new BorderLayout(15, 20));
        content.setOpaque(false);

        // Mission information card
        JPanel missionCard = new JPanel();

        missionCard.setLayout(
            new BoxLayout(missionCard, BoxLayout.Y_AXIS)
        );

        missionCard.setBackground(Color.WHITE);

        missionCard.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Mission objective
        JLabel objectiveHeading = new JLabel("Mission Objective");

        objectiveHeading.setFont(
            new Font("SansSerif", Font.BOLD, 17)
        );

        objective = new JTextArea();

        objective.setEditable(false);
        objective.setLineWrap(true);
        objective.setWrapStyleWord(true);
        objective.setRows(2);
        objective.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );
        objective.setBackground(Color.WHITE);

        priority = new JLabel();
        status = new JLabel();
        date = new JLabel();

        // Mission progress
        JLabel progressLabel = new JLabel("Mission Progress");

        progressLabel.setFont(
            new Font("SansSerif", Font.BOLD, 14)
        );

        progressBar = new JProgressBar(0, 100);
        progressBar.setString("Unavailable");
        progressBar.setStringPainted(true);

        progressBar.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 25)
        );

        // Assemble information card
        objectiveHeading.setAlignmentX(Component.LEFT_ALIGNMENT);
        objective.setAlignmentX(Component.LEFT_ALIGNMENT);
        priority.setAlignmentX(Component.LEFT_ALIGNMENT);
        status.setAlignmentX(Component.LEFT_ALIGNMENT);
        date.setAlignmentX(Component.LEFT_ALIGNMENT);
        progressLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        progressBar.setAlignmentX(Component.LEFT_ALIGNMENT);

        missionCard.add(objectiveHeading);
        missionCard.add(Box.createVerticalStrut(8));
        missionCard.add(objective);

        missionCard.add(Box.createVerticalStrut(12));
        missionCard.add(priority);
        missionCard.add(status);
        missionCard.add(date);

        missionCard.add(Box.createVerticalStrut(15));
        missionCard.add(progressLabel);
        missionCard.add(Box.createVerticalStrut(7));
        missionCard.add(progressBar);

        content.add(missionCard, BorderLayout.NORTH);

        // Assigned tasks table
        String[] columns = {
            "Task ID", "Task Title", "Agent ID", "Status"
        };

        taskTableModel =
            new DefaultTableModel(columns, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        JTable taskTable = new JTable(taskTableModel);
        taskTable.setRowHeight(35);
        taskTable.setFillsViewportHeight(true);

        // Table container
        JPanel taskPanel = new JPanel(new BorderLayout(10, 12));
        taskPanel.setOpaque(false);

        JLabel taskHeading = new JLabel("Assigned Tasks");
        taskHeading.setFont(
            new Font("SansSerif", Font.BOLD, 18)
        );

        taskPanel.add(taskHeading, BorderLayout.NORTH);

        taskPanel.add(
            new JScrollPane(taskTable),
            BorderLayout.CENTER
        );

        content.add(taskPanel, BorderLayout.CENTER);

        // Action buttons
        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        actions.setOpaque(false);

        addTaskButton = new JButton("Add Task");
        editMissionButton = new JButton("Edit Mission");
        JButton backButton = new JButton("Back");

        addTaskButton.addActionListener(e -> onAddTask.accept(missionId));
        editMissionButton.addActionListener(e -> onEdit.accept(missionId));
        backButton.addActionListener(e -> onBack.run());

        actions.add(addTaskButton);
        actions.add(editMissionButton);
        actions.add(backButton);

        content.add(actions, BorderLayout.SOUTH);

        add(content, BorderLayout.CENTER);
        displayMission(null, List.of(), 0);
    }

    public String getMissionId() {
        return missionId;
    }

    public void displayMission(Mission mission, List<Task> tasks, int completionPercent) {
        editMissionButton.setEnabled(mission != null);
        addTaskButton.setEnabled(mission != null);
        taskTableModel.setRowCount(0);
        progressBar.setValue(completionPercent);
        progressBar.setString(tasks.isEmpty() ? "Unavailable" : completionPercent + "%");
        progressBar.setToolTipText(mission != null && tasks.isEmpty() ? "This mission has no tasks." : null);
        if (mission == null) {
            missionId = null;
            missionHeading.setText("Select a mission in Mission Manager.");
            objective.setText("");
            priority.setText("");
            status.setText("");
            date.setText("");
            return;
        }

        missionId = mission.getMissionId();
        missionHeading.setText(missionId + " - " + mission.getTitle());
        objective.setText(mission.getObjective());
        objective.setCaretPosition(0);
        priority.setText("Priority: " + mission.getPriority());
        status.setText("Status: " + mission.getStatus());
        date.setText("Mission Date: " + mission.getDate());
        for (Task task : tasks) {
            taskTableModel.addRow(new Object[] {
                task.getTaskId(), task.getTitle(), task.getAgentId(), task.getStatus()
            });
        }
    }
}
