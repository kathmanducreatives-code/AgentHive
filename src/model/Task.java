package model;

public class Task {
    private final String taskId;
    private String title;
    private String missionId;
    private String agentId;
    private String priority;
    private String status;

    public Task(String taskId, String title, String missionId,
                String agentId, String priority, String status) {
        this.taskId = taskId;
        this.title = title;
        this.missionId = missionId;
        this.agentId = agentId;
        this.priority = priority;
        this.status = status;
    }

    public String getTaskId() { return taskId; }
    public String getTitle() { return title; }
    public String getMissionId() { return missionId; }
    public String getAgentId() { return agentId; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }

    void updateDetails(Task updatedTask) {
        title = updatedTask.getTitle();
        missionId = updatedTask.getMissionId();
        agentId = updatedTask.getAgentId();
        priority = updatedTask.getPriority();
        status = updatedTask.getStatus();
    }
}
