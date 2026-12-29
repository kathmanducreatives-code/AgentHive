package model;

import java.time.LocalDate;

public class Mission {
    private final String missionId;
    private String title;
    private String objective;
    private String priority;
    private LocalDate date;
    private String status;

    public Mission(String missionId, String title, String objective,
                   String priority, LocalDate date, String status) {
        this.missionId = missionId;
        this.title = title;
        this.objective = objective;
        this.priority = priority;
        this.date = date;
        this.status = status;
    }

    public String getMissionId() { return missionId; }
    public String getTitle() { return title; }
    public String getObjective() { return objective; }
    public String getPriority() { return priority; }
    public LocalDate getDate() { return date; }
    public String getStatus() { return status; }

    void updateDetails(Mission updatedMission) {
        title = updatedMission.getTitle();
        objective = updatedMission.getObjective();
        priority = updatedMission.getPriority();
        date = updatedMission.getDate();
        status = updatedMission.getStatus();
    }
}
