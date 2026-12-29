
package view;

import model.Agent;
import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class AgentFormPanel extends JPanel {

    private JTextField idField;
    private JTextField nameField;
    private JTextField specializationField;
    private JComboBox<String> statusField;
    private final JButton saveButton;
    private String editingAgentId;

    public AgentFormPanel(Runnable onCancel) {

        // Main panel configuration
        setLayout(new BorderLayout(15, 20));
        setBackground(AgentHiveTheme.CANVAS);

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Page header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        JLabel heading = new JLabel("Agent Form");

        heading.setFont(
            new Font("SansSerif", Font.BOLD, 28)
        );

        header.add(heading);

        header.add(new JLabel(
            "Register or update an agent in the workforce."
        ));

        add(header, BorderLayout.NORTH);

        // Form container
        JPanel formCard = new JPanel(
            new BorderLayout(15, 25)
        );

        formCard.setBackground(Color.WHITE);

        formCard.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // Initialize input fields
        idField = new JTextField();
        nameField = new JTextField();
        specializationField = new JTextField();

        statusField = new JComboBox<>(new String[] {
            "Available",
            "Busy",
            "Offline"
        });

        // Arrange fields in two columns
        JPanel fields = new JPanel(
            new GridLayout(2, 2, 20, 20)
        );

        fields.setOpaque(false);

        fields.add(createField("Agent ID", idField));

        fields.add(createField("Agent Name", nameField));

        fields.add(createField(
            "Specialization", specializationField
        ));

        fields.add(createField(
            "Availability", statusField
        ));

        formCard.add(fields, BorderLayout.NORTH);

        // Action buttons
        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        buttons.setOpaque(false);

        saveButton = new JButton("Save Agent");
        JButton cancelButton = new JButton("Cancel");

        // Clear fields and return to Agent Registry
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

    public void addSaveListener(Consumer<Agent> onSave) {
        saveButton.addActionListener(e -> {
            Agent input = new Agent(
                isEditing() ? editingAgentId : idField.getText(),
                nameField.getText(),
                specializationField.getText(),
                (String) statusField.getSelectedItem()
            );
            onSave.accept(input);
        });
    }

    public boolean isEditing() {
        return editingAgentId != null;
    }

    public void editAgent(Agent agent) {
        editingAgentId = agent.getAgentId();
        idField.setText(editingAgentId);
        idField.setEditable(false);
        nameField.setText(agent.getName());
        specializationField.setText(agent.getSpecialization());
        statusField.setSelectedItem(agent.getStatus());
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(
            this, message, "Save Agent", JOptionPane.ERROR_MESSAGE
        );
    }

    // Reusable labeled input component
    private JPanel createField(
            String title, JComponent input) {

        JPanel field = new JPanel(
            new BorderLayout(5, 8)
        );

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

    // Reset form fields
    public void clearForm() {

        editingAgentId = null;
        idField.setEditable(true);
        idField.setText("");
        nameField.setText("");
        specializationField.setText("");
        statusField.setSelectedIndex(0);
    }
}
