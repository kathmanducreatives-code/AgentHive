package controller;

import model.Mission;
import model.MissionRepository;
import model.TaskRepository;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;

public class MissionController {
    private final MissionRepository repository;
    private final TaskRepository taskRepository;

    public MissionController(MissionRepository repository) {
        this(repository, new TaskRepository());
    }

    public MissionController(MissionRepository repository, TaskRepository taskRepository) {
        this.repository = repository;
        this.taskRepository = taskRepository;
    }

    public record MissionInput(String missionId, String title, String objective,
                               String priority, String date, String status) { }

    public void createMission(MissionInput input) {
        repository.addMission(validateMission(input));
    }

    public List<Mission> getAllMissions() {
        return repository.getAllMissions();
    }

    public Mission getMissionById(String missionId) {
        return repository.getMissionById(missionId);
    }

    public void updateMission(MissionInput input) {
        repository.updateMission(validateMission(input));
    }

    public void deleteMission(String missionId) {
        if (taskRepository.hasTasksForMission(missionId)) {
            throw new IllegalArgumentException(
                "Mission " + missionId + " has assigned tasks. Reassign or delete those tasks first."
            );
        }
        repository.deleteMission(missionId);
    }

    public int getActiveMissionCount() {
        return repository.getActiveMissionCount();
    }

    private Mission validateMission(MissionInput input) {
        String id = requiredText(input.missionId(), "Mission ID").toUpperCase(Locale.ROOT);
        String title = requiredText(input.title(), "Mission title");
        String objective = requiredText(input.objective(), "Mission objective");
        String dateText = requiredText(input.date(), "Mission date");
        String priority = input.priority();
        String status = input.status();

        if (!id.matches("M[0-9]{3}")) {
            throw new IllegalArgumentException("Mission ID must follow the format M001.");
        }
        if (!"Low".equals(priority) && !"Medium".equals(priority) && !"High".equals(priority)) {
            throw new IllegalArgumentException("Please select a valid mission priority.");
        }
        if (!"Pending".equals(status) && !"In Progress".equals(status) && !"Completed".equals(status)) {
            throw new IllegalArgumentException("Please select a valid mission status.");
        }

        String dateError = "Enter a valid mission date in YYYY-MM-DD format.";
        if (!dateText.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {
            throw new IllegalArgumentException(dateError);
        }
        LocalDate date;
        try {
            date = LocalDate.parse(dateText);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException(dateError, ex);
        }
        return new Mission(id, title, objective, priority, date, status);
    }

    private String requiredText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required.");
        }
        return value.strip();
    }
}
