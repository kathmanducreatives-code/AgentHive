package controller;

import model.Agent;
import model.AgentRepository;
import model.Mission;
import model.MissionRepository;
import model.Task;
import model.TaskRepository;
import java.util.List;
import java.util.Locale;

public class TaskController {
    private final TaskRepository repository;
    private final MissionRepository missionRepository;
    private final AgentRepository agentRepository;

    public TaskController(TaskRepository repository, MissionRepository missionRepository,
                          AgentRepository agentRepository) {
        this.repository = repository;
        this.missionRepository = missionRepository;
        this.agentRepository = agentRepository;
    }

    public List<Task> getAllTasks() {
        return repository.getAllTasks();
    }

    public List<Task> getTasksForMission(String missionId) {
        return repository.getTasksForMission(missionId);
    }

    public List<Mission> getAvailableMissions() {
        return missionRepository.getAllMissions();
    }

    public List<Agent> getAvailableAgents() {
        return agentRepository.getAllAgents();
    }

    public Task getTaskById(String taskId) {
        return repository.getTaskById(taskId);
    }

    public void createTask(Task task) {
        repository.addTask(validateTask(task));
    }

    public void updateTask(Task task) {
        repository.updateTask(validateTask(task));
    }

    public void deleteTask(String taskId) {
        repository.deleteTask(taskId);
    }

    public record TaskSummary(int total, int pending, int completed) {
        public int completionPercent() {
            return total == 0 ? 0 : (int) Math.round(100.0 * completed / total);
        }
    }

    public static TaskSummary summarize(List<Task> tasks) {
        int pending = 0;
        int completed = 0;
        for (Task task : tasks) {
            if ("Pending".equals(task.getStatus())) {
                pending++;
            } else if ("Completed".equals(task.getStatus())) {
                completed++;
            }
        }
        return new TaskSummary(tasks.size(), pending, completed);
    }

    private Task validateTask(Task task) {
        String id = requiredText(task.getTaskId(), "Task ID").toUpperCase(Locale.ROOT);
        String title = requiredText(task.getTitle(), "Task title");
        String missionId = requiredText(task.getMissionId(), "Mission");
        String agentId = requiredText(task.getAgentId(), "Assigned agent");
        String priority = task.getPriority();
        String status = task.getStatus();

        if (!id.matches("T[0-9]{3}")) {
            throw new IllegalArgumentException("Task ID must follow the format T001.");
        }
        if (!"Low".equals(priority) && !"Medium".equals(priority) && !"High".equals(priority)) {
            throw new IllegalArgumentException("Please select a valid task priority.");
        }
        if (!"Pending".equals(status) && !"In Progress".equals(status) && !"Completed".equals(status)) {
            throw new IllegalArgumentException("Please select a valid task status.");
        }

        Mission mission = missionRepository.getMissionById(missionId);
        Agent agent = agentRepository.getAgentById(agentId);
        return new Task(id, title, mission.getMissionId(), agent.getAgentId(), priority, status);
    }

    private String requiredText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required.");
        }
        return value.strip();
    }
}
