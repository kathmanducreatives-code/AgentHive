
package view;

import controller.MissionController.MissionInput;
import model.Mission;
import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class MissionFormPanel extends JPanel {

    private JTextField idField;
    private JTextField titleField;
    private JTextArea objectiveField;
    private JComboBox<String> priorityField;
    private JTextField dateField;
    private JComboBox<String> statusField;
    private final JButton saveButton;
    private String editingMissionId;

    public MissionFormPanel(Runnable onCancel) {

        // Main panel configuration
        setLayout(new BorderLayout(15, 20));
        setBackground(AgentHiveTheme.CANVAS);

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Page header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);

        JLabel heading = new JLabel("Mission Form");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));

        header.add(heading);
        header.add(new JLabel(
            "Create or update a business mission."
        ));

        add(header, BorderLayout.NORTH);

        // White form container
        JPanel formCard = new JPanel();
        formCard.setLayout(
            new BoxLayout(formCard, BoxLayout.Y_AXIS)
        );

        formCard.setBackground(Color.WHITE);

        formCard.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // Initialize input fields
        idField = new JTextField();
        titleField = new JTextField();

        objectiveField = new JTextArea(4, 25);
        objectiveField.setLineWrap(true);
        objectiveField.setWrapStyleWord(true);

        priorityField = new JComboBox<>(new String[] {
            "Low", "Medium", "High"
        });

        priorityField.setSelectedItem("Medium");

        dateField = new JTextField();
        dateField.setToolTipText("Enter date as YYYY-MM-DD");

        statusField = new JComboBox<>(new String[] {
            "Pending", "In Progress", "Completed"
        });

        // First row: ID and title
        JPanel firstRow = new JPanel(
            new GridLayout(1, 2, 20, 10)
        );

        firstRow.setOpaque(false);

        firstRow.add(createField("Mission ID", idField));
        firstRow.add(createField("Mission Title", titleField));

        // Objective field
        JScrollPane objectiveScroll =
            new JScrollPane(objectiveField);

        objectiveScroll.setPreferredSize(
            new Dimension(400, 100)
        );

        // Second row: Priority and date
        JPanel secondRow = new JPanel(
            new GridLayout(1, 2, 20, 10)
        );

        secondRow.setOpaque(false);

        secondRow.add(
            createField("Priority", priorityField)
        );

        secondRow.add(
            createField("Mission Date (YYYY-MM-DD)", dateField)
        );

        // Third row: Status
        JPanel thirdRow = new JPanel(
            new GridLayout(1, 2, 20, 10)
        );

        thirdRow.setOpaque(false);
        thirdRow.add(createField("Status", statusField));
        thirdRow.add(Box.createGlue());

        // Buttons
        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        buttons.setOpaque(false);

        saveButton = new JButton("Save Mission");
        JButton cancelButton = new JButton("Cancel");

        cancelButton.addActionListener(e -> {
            clearForm();
            onCancel.run();
        });

        buttons.add(saveButton);
        buttons.add(cancelButton);

        // Assemble form
        formCard.add(firstRow);
        formCard.add(Box.createVerticalStrut(20));

        formCard.add(
            createField("Mission Objective", objectiveScroll)
        );

        formCard.add(Box.createVerticalStrut(20));
        formCard.add(secondRow);
        formCard.add(Box.createVerticalStrut(20));
        formCard.add(thirdRow);
        formCard.add(Box.createVerticalStrut(25));
        formCard.add(buttons);

        // Place form at top of content area
        JPanel container = new JPanel(new BorderLayout());
        container.setOpaque(false);
        container.add(formCard, BorderLayout.NORTH);

        add(container, BorderLayout.CENTER);
    }

    public void addSaveListener(Consumer<MissionInput> onSave) {
        saveButton.addActionListener(e -> onSave.accept(new MissionInput(
            isEditing() ? editingMissionId : idField.getText(),
            titleField.getText(), objectiveField.getText(),
            (String) priorityField.getSelectedItem(), dateField.getText(),
            (String) statusField.getSelectedItem()
        )));
    }

    public boolean isEditing() {
        return editingMissionId != null;
    }

    public void editMission(Mission mission) {
        editingMissionId = mission.getMissionId();
        idField.setText(editingMissionId);
        idField.setEditable(false);
        titleField.setText(mission.getTitle());
        objectiveField.setText(mission.getObjective());
        priorityField.setSelectedItem(mission.getPriority());
        dateField.setText(mission.getDate().toString());
        statusField.setSelectedItem(mission.getStatus());
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(
            this, message, "Save Mission", JOptionPane.ERROR_MESSAGE
        );
    }

    // Reusable input component
    private JPanel createField(String title, JComponent input) {

        JPanel field = new JPanel(new BorderLayout(5, 8));
        field.setOpaque(false);

        JLabel label = new JLabel(title);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));

        if (!(input instanceof JScrollPane)) {
            input.setPreferredSize(new Dimension(200, 38));
        }

        field.add(label, BorderLayout.NORTH);
        field.add(input, BorderLayout.CENTER);

        return field;
    }

    // Reset the form
    public void clearForm() {

        editingMissionId = null;
        idField.setEditable(true);
        idField.setText("");
        titleField.setText("");
        objectiveField.setText("");
        dateField.setText("");

        priorityField.setSelectedItem("Medium");
        statusField.setSelectedItem("Pending");
    }
}
