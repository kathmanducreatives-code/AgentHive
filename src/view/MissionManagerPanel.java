
package view;

import controller.TaskController.TaskSummary;
import model.Mission;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class MissionManagerPanel extends JPanel {
    private final DefaultTableModel tableModel;
    private final JTable missionTable;
    private final JButton detailsButton;
    private final JButton editButton;
    private final JButton deleteButton;

    public MissionManagerPanel(Runnable onAdd) {

        // Main panel configuration
        setLayout(new BorderLayout(15, 20));
        setBackground(AgentHiveTheme.CANVAS);

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        JLabel heading = new JLabel("Mission Manager");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitle = new JLabel(
            "Create objectives and manage mission progress."
        );

        header.add(heading);
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        // Table columns
        String[] columns = {
            "Mission ID",
            "Mission Title",
            "Priority",
            "Progress",
            "Status"
        };

        // Read-only table model
        tableModel =
            new DefaultTableModel(columns, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        // Mission table
        missionTable = new JTable(tableModel);

        missionTable.setRowHeight(38);
        missionTable.setFont(
            new Font("SansSerif", Font.PLAIN, 13)
        );

        missionTable.setFillsViewportHeight(true);
        missionTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        // Configure table header
        missionTable.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );

        // Add scrolling functionality
        JScrollPane scrollPane = new JScrollPane(missionTable);

        add(scrollPane, BorderLayout.CENTER);

        // Action button panel
        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        actions.setOpaque(false);

        JButton addButton = new JButton("New Mission");
        detailsButton = new JButton("View Details");
        editButton = new JButton("Edit Mission");
        deleteButton = new JButton("Delete Mission");

        addButton.addActionListener(e -> onAdd.run());
        detailsButton.setEnabled(false);
        editButton.setEnabled(false);
        deleteButton.setEnabled(false);
        missionTable.getSelectionModel().addListSelectionListener(e -> {
            boolean selected = missionTable.getSelectedRow() >= 0;
            detailsButton.setEnabled(selected);
            editButton.setEnabled(selected);
            deleteButton.setEnabled(selected);
        });

        // Add buttons
        actions.add(addButton);
        actions.add(detailsButton);
        actions.add(editButton);
        actions.add(deleteButton);

        add(actions, BorderLayout.SOUTH);
    }

    public void refreshTable(List<Mission> missions, Function<String, TaskSummary> getTaskSummary) {
        tableModel.setRowCount(0);
        for (Mission mission : missions) {
            TaskSummary summary = getTaskSummary.apply(mission.getMissionId());
            String progress = summary.total() == 0 ? "Unavailable" : summary.completionPercent() + "%";
            tableModel.addRow(new Object[] {
                mission.getMissionId(), mission.getTitle(), mission.getPriority(),
                progress, mission.getStatus()
            });
        }
    }

    public void addDetailsListener(Consumer<String> onDetails) {
        detailsButton.addActionListener(e -> withSelectedMission(onDetails));
    }

    public void addEditListener(Consumer<String> onEdit) {
        editButton.addActionListener(e -> withSelectedMission(onEdit));
    }

    public void addDeleteListener(Consumer<String> onDelete) {
        deleteButton.addActionListener(e -> withSelectedMission(missionId -> {
            Object[] options = {"Delete", "Cancel"};
            int choice = JOptionPane.showOptionDialog(
                this, "Delete mission " + missionId + "?", "Delete Mission",
                JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE,
                null, options, options[1]
            );
            if (choice == 0) {
                onDelete.accept(missionId);
            }
        }));
    }

    private void withSelectedMission(Consumer<String> action) {
        String missionId = getSelectedMissionId();
        if (missionId != null) {
            action.accept(missionId);
        }
    }

    public String getSelectedMissionId() {
        int selectedRow = missionTable.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }
        int modelRow = missionTable.convertRowIndexToModel(selectedRow);
        return (String) tableModel.getValueAt(modelRow, 0);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(
            this, message, "Mission Manager", JOptionPane.ERROR_MESSAGE
        );
    }
}
