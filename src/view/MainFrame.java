
package view;

import controller.AgentController;
import controller.MissionController;
import controller.TaskController;
import controller.TaskController.TaskSummary;
import model.AgentRepository;
import model.Mission;
import model.MissionRepository;
import model.Task;
import model.TaskRepository;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class MainFrame extends JFrame {

    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private boolean taskFormOpenedFromMission;

    public MainFrame(
            AgentRepository repository, MissionRepository missionRepository, TaskRepository taskRepository,
            Runnable onLogout) {

        // Main window
        setTitle(AgentHiveTheme.WINDOW_TITLE);
        setSize(1200, 750);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();

        sidebar.setLayout(
            new BoxLayout(sidebar, BoxLayout.Y_AXIS)
        );

        sidebar.setBackground(AgentHiveTheme.MIDNIGHT);

        sidebar.setPreferredSize(
            new Dimension(220, 0)
        );

        sidebar.setBorder(
            BorderFactory.createEmptyBorder(24, 16, 24, 16)
        );

        // Logo
        JLabel logo = new JLabel(AgentHiveTheme.NAME);

        logo.setForeground(AgentHiveTheme.HONEY);

        logo.setFont(
            new Font("SansSerif", Font.BOLD, 23)
        );

        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(24));

        AgentController agentController = new AgentController(repository, taskRepository);
        CommandCenterPanel overview = new CommandCenterPanel(repository);
        AgentFormPanel agentForm = new AgentFormPanel(
            () -> cards.show(content, "Agents")
        );
        Runnable showCreateForm = () -> {
            if (agentForm.isEditing()) {
                agentForm.clearForm();
            }
            cards.show(content, "Agent Form");
        };
        AgentRegistryPanel registry = new AgentRegistryPanel(repository, showCreateForm);
        Runnable refreshAgentViews = () -> {
            registry.refreshTable();
            overview.refreshDashboard();
        };

        registry.addEditListener(agentId -> {
            try {
                agentForm.editAgent(agentController.getAgentById(agentId));
            } catch (IllegalArgumentException ex) {
                registry.showError(ex.getMessage());
                return;
            }
            cards.show(content, "Agent Form");
        });

        registry.addDeleteListener(agentId -> {
            try {
                agentController.deleteAgent(agentId);
            } catch (IllegalArgumentException ex) {
                registry.showError(ex.getMessage());
                return;
            }
            refreshAgentViews.run();
        });

        agentForm.addSaveListener(input -> {
            try {
                if (agentForm.isEditing()) {
                    agentController.updateAgent(input);
                } else {
                    agentController.createAgent(input);
                }
            } catch (IllegalArgumentException ex) {
                agentForm.showError(ex.getMessage());
                return;
            }

            refreshAgentViews.run();
            agentForm.clearForm();
            cards.show(content, "Agents");
        });

        addPage(sidebar, "Overview", overview);
        addPage(sidebar, "Agents", registry);
        addPage(sidebar, "Agent Form", agentForm, showCreateForm);

        TaskController taskController = new TaskController(taskRepository, missionRepository, repository);
        Runnable leaveTaskForm = () -> cards.show(content, taskFormOpenedFromMission ? "Mission Details" : "Tasks");
        TaskFormPanel taskForm = new TaskFormPanel(leaveTaskForm);
        Consumer<String> showCreateTask = missionId -> {
            taskFormOpenedFromMission = missionId != null;
            taskForm.startCreate(taskController.getAvailableMissions(), taskController.getAvailableAgents(), missionId);
            cards.show(content, "Task Form");
        };
        Runnable refreshMissions = addMissionPages(
            sidebar, missionRepository, taskRepository, overview, taskController, showCreateTask
        );
        addTaskPages(sidebar, overview, taskController, taskForm, showCreateTask, leaveTaskForm, refreshMissions);

        // Other pages
        addPage(sidebar, "History",
            new ExecutionHistoryPanel()
        );

        addPage(sidebar, "Recycle Bin",
            new RecycleBinPanel()
        );

        addPage(sidebar, "Analytics",
            new AnalyticsPanel()
        );

        // Logout section
        sidebar.add(Box.createVerticalGlue());

        JButton logoutButton = new JButton("Logout");
        AgentHiveTheme.styleSidebarButton(logoutButton);

        logoutButton.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        logoutButton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 38)
        );

        logoutButton.addActionListener(e -> {

            dispose();
            onLogout.run();
        });

        sidebar.add(logoutButton);

        // Assemble main window
        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);

        cards.show(content, "Overview");
    }

    private Runnable addMissionPages(JPanel sidebar, MissionRepository repository,
                                     TaskRepository taskRepository, CommandCenterPanel overview,
                                     TaskController taskController, Consumer<String> showCreateTask) {
        MissionController controller = new MissionController(repository, taskRepository);
        Runnable showMissions = () -> cards.show(content, "Missions");
        MissionFormPanel form = new MissionFormPanel(showMissions);
        Runnable showCreateForm = () -> {
            if (form.isEditing()) {
                form.clearForm();
            }
            cards.show(content, "Mission Form");
        };
        MissionManagerPanel manager = new MissionManagerPanel(showCreateForm);

        Consumer<String> showEditForm = missionId -> {
            try {
                form.editMission(controller.getMissionById(missionId));
            } catch (IllegalArgumentException ex) {
                manager.showError(ex.getMessage());
                return;
            }
            cards.show(content, "Mission Form");
        };
        MissionDetailsPanel details = new MissionDetailsPanel(showMissions, showEditForm, showCreateTask);
        Consumer<Mission> displayMission = mission -> {
            List<Task> tasks = taskController.getTasksForMission(mission.getMissionId());
            details.displayMission(mission, tasks, TaskController.summarize(tasks).completionPercent());
        };
        Consumer<String> showDetails = missionId -> {
            try {
                displayMission.accept(controller.getMissionById(missionId));
            } catch (IllegalArgumentException ex) {
                manager.showError(ex.getMessage());
                return;
            }
            cards.show(content, "Mission Details");
        };
        Runnable refreshMissions = () -> {
            manager.refreshTable(controller.getAllMissions(),
                missionId -> TaskController.summarize(taskController.getTasksForMission(missionId)));
            overview.setActiveMissionCount(controller.getActiveMissionCount());
            if (details.getMissionId() != null) {
                displayMission.accept(controller.getMissionById(details.getMissionId()));
            }
        };

        manager.addDetailsListener(showDetails);
        manager.addEditListener(showEditForm);
        manager.addDeleteListener(missionId -> {
            try {
                controller.deleteMission(missionId);
            } catch (IllegalArgumentException ex) {
                manager.showError(ex.getMessage());
                return;
            }
            if (missionId.equals(details.getMissionId())) {
                details.displayMission(null, List.of(), 0);
            }
            refreshMissions.run();
        });
        form.addSaveListener(input -> {
            try {
                if (form.isEditing()) {
                    controller.updateMission(input);
                } else {
                    controller.createMission(input);
                }
            } catch (IllegalArgumentException ex) {
                form.showError(ex.getMessage());
                return;
            }
            refreshMissions.run();
            form.clearForm();
            showMissions.run();
        });

        refreshMissions.run();
        addPage(sidebar, "Missions", manager);
        addPage(sidebar, "Mission Details", details, () -> {
            String selectedId = manager.getSelectedMissionId();
            if (manager.isShowing() && selectedId != null) {
                showDetails.accept(selectedId);
            } else {
                cards.show(content, "Mission Details");
            }
        });
        addPage(sidebar, "Mission Form", form, showCreateForm);
        return refreshMissions;
    }

    private void addTaskPages(JPanel sidebar, CommandCenterPanel overview, TaskController controller,
                              TaskFormPanel form, Consumer<String> showCreateTask,
                              Runnable leaveTaskForm, Runnable refreshMissions) {
        Runnable showTaskForm = () -> showCreateTask.accept(null);
        TaskManagerPanel manager = new TaskManagerPanel(showTaskForm);
        Runnable refreshTasks = () -> {
            List<Task> tasks = controller.getAllTasks();
            manager.refreshTable(tasks);
            TaskSummary summary = TaskController.summarize(tasks);
            overview.setTaskStatistics(summary.pending(), summary.completionPercent());
        };

        manager.addEditListener(taskId -> {
            try {
                form.editTask(controller.getTaskById(taskId), controller.getAvailableMissions(),
                    controller.getAvailableAgents());
            } catch (IllegalArgumentException ex) {
                manager.showError(ex.getMessage());
                return;
            }
            taskFormOpenedFromMission = false;
            cards.show(content, "Task Form");
        });
        manager.addDeleteListener(taskId -> {
            try {
                controller.deleteTask(taskId);
            } catch (IllegalArgumentException ex) {
                manager.showError(ex.getMessage());
                return;
            }
            refreshTasks.run();
            refreshMissions.run();
        });
        form.addSaveListener(task -> {
            try {
                if (form.isEditing()) {
                    controller.updateTask(task);
                } else {
                    controller.createTask(task);
                }
            } catch (IllegalArgumentException ex) {
                form.showError(ex.getMessage());
                return;
            }
            refreshTasks.run();
            refreshMissions.run();
            form.clearForm();
            leaveTaskForm.run();
        });
        refreshTasks.run();
        addPage(sidebar, "Tasks", manager);
        addPage(sidebar, "Task Form", form, showTaskForm);
    }

    // Reusable navigation method
    private void addPage(
            JPanel sidebar, String name, JPanel panel) {
        addPage(sidebar, name, panel, () -> cards.show(content, name));
    }

    private void addPage(
            JPanel sidebar, String name, JPanel panel, Runnable onNavigate) {
        content.add(panel, name);

        JButton button = new JButton(name);
        AgentHiveTheme.styleSidebarButton(button);

        button.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );

        button.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        button.setHorizontalAlignment(
            SwingConstants.LEFT
        );

        button.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 34)
        );

        button.addActionListener(e -> onNavigate.run());

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(5));
    }
}
