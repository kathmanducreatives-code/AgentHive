package view;

import model.Task;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class TaskManagerPanel extends JPanel {
    private final DefaultTableModel tableModel;
    private final JTable taskTable;
    private final JButton editButton;
    private final JButton deleteButton;

    public TaskManagerPanel(Runnable onAdd) {
        setLayout(new BorderLayout(15, 20));
        setBackground(AgentHiveTheme.CANVAS);
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);
        JLabel heading = new JLabel("Task Manager");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));
        header.add(heading);
        header.add(new JLabel("Manage tasks and their assignments."));
        add(header, BorderLayout.NORTH);

        String[] columns = {"Task ID", "Task Title", "Mission ID", "Assigned Agent ID", "Priority", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        taskTable = new JTable(tableModel);
        taskTable.setRowHeight(38);
        taskTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        taskTable.setFillsViewportHeight(true);
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        add(new JScrollPane(taskTable), BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        actions.setOpaque(false);
        JButton addButton = new JButton("New Task");
        editButton = new JButton("Edit Task");
        deleteButton = new JButton("Delete Task");
        editButton.setEnabled(false);
        deleteButton.setEnabled(false);
        taskTable.getSelectionModel().addListSelectionListener(e -> {
            boolean selected = taskTable.getSelectedRow() >= 0;
            editButton.setEnabled(selected);
            deleteButton.setEnabled(selected);
        });

        addButton.addActionListener(e -> onAdd.run());
        actions.add(addButton);
        actions.add(editButton);
        actions.add(deleteButton);
        add(actions, BorderLayout.SOUTH);
    }

    public void addEditListener(Consumer<String> onEdit) {
        editButton.addActionListener(e -> withSelectedTask(onEdit));
    }

    public void addDeleteListener(Consumer<String> onDelete) {
        deleteButton.addActionListener(e -> withSelectedTask(taskId -> {
            Object[] options = {"Delete", "Cancel"};
            int choice = JOptionPane.showOptionDialog(
                this, "Delete task " + taskId + "?", "Delete Task",
                JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE,
                null, options, options[1]
            );
            if (choice == 0) {
                onDelete.accept(taskId);
            }
        }));
    }

    public void refreshTable(List<Task> tasks) {
        tableModel.setRowCount(0);
        for (Task task : tasks) {
            tableModel.addRow(new Object[] {
                task.getTaskId(), task.getTitle(), task.getMissionId(),
                task.getAgentId(), task.getPriority(), task.getStatus()
            });
        }
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Task Manager", JOptionPane.ERROR_MESSAGE);
    }

    private void withSelectedTask(Consumer<String> action) {
        int row = taskTable.getSelectedRow();
        if (row >= 0) {
            int modelRow = taskTable.convertRowIndexToModel(row);
            action.accept((String) tableModel.getValueAt(modelRow, 0));
        }
    }
}
