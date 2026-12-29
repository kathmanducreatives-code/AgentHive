
package view;

import model.Agent;
import model.AgentRepository;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.function.Consumer;

public class AgentRegistryPanel extends JPanel {

    private final AgentRepository repository;
    private DefaultTableModel tableModel;
    private final JTable table;
    private final JButton editButton;
    private final JButton deleteButton;

    public AgentRegistryPanel(
            AgentRepository repository, Runnable onAdd) {

        this.repository = repository;

        setLayout(new BorderLayout(15, 20));
        setBackground(AgentHiveTheme.CANVAS);

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        JLabel heading = new JLabel("Agent Registry");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));

        header.add(heading);
        header.add(new JLabel(
            "Register and manage your AI workforce."
        ));

        add(header, BorderLayout.NORTH);

        // Table columns
        String[] columns = {
            "Agent ID", "Name", "Specialization", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        table.setRowHeight(35);
        table.setFillsViewportHeight(true);

        table.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Action buttons
        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        actions.setOpaque(false);

        JButton addButton = new JButton("Add Agent");
        editButton = new JButton("Edit Agent");
        deleteButton = new JButton("Delete Agent");

        // Navigate to Agent Form
        addButton.addActionListener(e -> onAdd.run());

        editButton.setEnabled(false);
        deleteButton.setEnabled(false);
        table.getSelectionModel().addListSelectionListener(e -> {
            boolean hasSelection = table.getSelectedRow() >= 0;
            editButton.setEnabled(hasSelection);
            deleteButton.setEnabled(hasSelection);
        });
        actions.add(addButton);
        actions.add(editButton);
        actions.add(deleteButton);

        add(actions, BorderLayout.SOUTH);

        refreshTable();
    }

    public void addEditListener(Consumer<String> onEdit) {
        editButton.addActionListener(e -> withSelectedAgent(onEdit));
    }

    public void addDeleteListener(Consumer<String> onDelete) {
        deleteButton.addActionListener(e -> withSelectedAgent(agentId -> {
            if (confirmDelete(agentId)) {
                onDelete.accept(agentId);
            }
        }));
    }

    private void withSelectedAgent(Consumer<String> action) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int modelRow = table.convertRowIndexToModel(selectedRow);
            String agentId = (String) tableModel.getValueAt(modelRow, 0);
            action.accept(agentId);
        }
    }

    private boolean confirmDelete(String agentId) {
        Object[] options = {"Delete", "Cancel"};
        return JOptionPane.showOptionDialog(
            this, "Delete agent " + agentId + "?", "Delete Agent",
            JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE,
            null, options, options[1]
        ) == 0;
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(
            this, message, "Agent Registry", JOptionPane.ERROR_MESSAGE
        );
    }

    // Refresh table from ArrayList
    public void refreshTable() {

        tableModel.setRowCount(0);

        for (Agent agent : repository.getAllAgents()) {

            tableModel.addRow(new Object[] {

                agent.getAgentId(),
                agent.getName(),
                agent.getSpecialization(),
                agent.getStatus()

            });
        }
    }
}
