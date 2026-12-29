
package view;

import model.Agent;
import model.Mission;
import model.Task;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class TaskFormPanel extends JPanel {

    private JTextField idField;
    private JTextField titleField;
    private JComboBox<ReferenceOption> missionField;
    private JComboBox<ReferenceOption> agentField;
    private JComboBox<String> priorityField;
    private JComboBox<String> statusField;
    private final JButton saveButton;
    private String editingTaskId;

    private record ReferenceOption(String id, String label) {
        @Override
        public String toString() {
            return label;
        }
    }

    public TaskFormPanel(Runnable onCancel) {

        // Main panel configuration
        setLayout(new BorderLayout(15, 20));
        setBackground(AgentHiveTheme.CANVAS);

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Page header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        JLabel heading = new JLabel("Task Form");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));

        header.add(heading);
        header.add(new JLabel(
            "Create or update an agent task."
        ));

        add(header, BorderLayout.NORTH);

        // White form container
        JPanel formCard = new JPanel(
            new BorderLayout(15, 25)
        );

        formCard.setBackground(Color.WHITE);

        formCard.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // Input fields
        idField = new JTextField();
        titleField = new JTextField();

        missionField = new JComboBox<>();
        agentField = new JComboBox<>();

        priorityField = new JComboBox<>(new String[] {
            "Low", "Medium", "High"
        });

        priorityField.setSelectedItem("Medium");

        statusField = new JComboBox<>(new String[] {
            "Pending",
            "In Progress",
            "Completed"
        });

        // Two-column form layout
        JPanel fields = new JPanel(
            new GridLayout(3, 2, 20, 20)
        );

        fields.setOpaque(false);

        fields.add(createField("Task ID", idField));
        fields.add(createField("Task Title", titleField));
        fields.add(createField("Mission", missionField));
        fields.add(createField("Assigned Agent", agentField));
        fields.add(createField("Priority", priorityField));
        fields.add(createField("Status", statusField));

        formCard.add(fields, BorderLayout.NORTH);

        // Action buttons
        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        buttons.setOpaque(false);

        saveButton = new JButton("Save Task");
        JButton cancelButton = new JButton("Cancel");

        cancelButton.addActionListener(e -> {
            clearForm();
            onCancel.run();
        });

        buttons.add(saveButton);
        buttons.add(cancelButton);

        formCard.add(buttons, BorderLayout.CENTER);

        // Position form at top of page
        JPanel container = new JPanel(new BorderLayout());
        container.setOpaque(false);
        container.add(formCard, BorderLayout.NORTH);

        add(container, BorderLayout.CENTER);
    }

    public void addSaveListener(Consumer<Task> onSave) {
        saveButton.addActionListener(e -> onSave.accept(new Task(
            isEditing() ? editingTaskId : idField.getText(),
            titleField.getText(), selectedId(missionField), selectedId(agentField),
            (String) priorityField.getSelectedItem(), (String) statusField.getSelectedItem()
        )));
    }

    public boolean isEditing() {
        return editingTaskId != null;
    }

    public void startCreate(List<Mission> missions, List<Agent> agents, String missionId) {
        loadReferences(missions, agents);
        clearForm();
        selectReference(missionField, missionId);
    }

    public void editTask(Task task, List<Mission> missions, List<Agent> agents) {
        loadReferences(missions, agents);
        editingTaskId = task.getTaskId();
        idField.setText(editingTaskId);
        idField.setEditable(false);
        titleField.setText(task.getTitle());
        selectReference(missionField, task.getMissionId());
        selectReference(agentField, task.getAgentId());
        priorityField.setSelectedItem(task.getPriority());
        statusField.setSelectedItem(task.getStatus());
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Save Task", JOptionPane.ERROR_MESSAGE);
    }

    private void loadReferences(List<Mission> missions, List<Agent> agents) {
        missionField.removeAllItems();
        missionField.addItem(new ReferenceOption(null, "Select Mission"));
        for (Mission mission : missions) {
            String id = mission.getMissionId();
            missionField.addItem(new ReferenceOption(id, id + " - " + mission.getTitle()));
        }

        agentField.removeAllItems();
        agentField.addItem(new ReferenceOption(null, "Select Agent"));
        for (Agent agent : agents) {
            String id = agent.getAgentId();
            agentField.addItem(new ReferenceOption(id, id + " - " + agent.getName()));
        }
    }

    private String selectedId(JComboBox<ReferenceOption> field) {
        ReferenceOption option = (ReferenceOption) field.getSelectedItem();
        return option == null ? null : option.id();
    }

    private void selectReference(JComboBox<ReferenceOption> field, String id) {
        if (id != null) {
            for (int index = 1; index < field.getItemCount(); index++) {
                if (id.equals(field.getItemAt(index).id())) {
                    field.setSelectedIndex(index);
                    return;
                }
            }
        }
        field.setSelectedIndex(0);
    }

    // Reusable labeled input component
    private JPanel createField(String title, JComponent input) {

        JPanel field = new JPanel(new BorderLayout(5, 8));
        field.setOpaque(false);

        JLabel label = new JLabel(title);

        label.setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );

        input.setPreferredSize(
            new Dimension(200, 38)
        );

        field.add(label, BorderLayout.NORTH);
        field.add(input, BorderLayout.CENTER);

        return field;
    }

    // Clear form inputs
    public void clearForm() {

        editingTaskId = null;
        idField.setEditable(true);
        idField.setText("");
        titleField.setText("");

        missionField.setSelectedIndex(0);
        agentField.setSelectedIndex(0);
        priorityField.setSelectedItem("Medium");
        statusField.setSelectedItem("Pending");
    }
}
