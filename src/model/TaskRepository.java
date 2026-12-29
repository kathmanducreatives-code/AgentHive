package model;

import java.util.ArrayList;

public class TaskRepository {
    private final ArrayList<Task> tasks = new ArrayList<>();

    public ArrayList<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    public ArrayList<Task> getTasksForMission(String missionId) {
        ArrayList<Task> missionTasks = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getMissionId().equalsIgnoreCase(missionId)) {
                missionTasks.add(task);
            }
        }
        return missionTasks;
    }

    public boolean hasTasksForMission(String missionId) {
        for (Task task : tasks) {
            if (task.getMissionId().equalsIgnoreCase(missionId)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasTasksForAgent(String agentId) {
        for (Task task : tasks) {
            if (task.getAgentId().equalsIgnoreCase(agentId)) {
                return true;
            }
        }
        return false;
    }

    public void addTask(Task task) {
        if (findTaskIndex(task.getTaskId()) >= 0) {
            throw new IllegalArgumentException("A task with this ID already exists.");
        }
        tasks.add(task);
    }

    public Task getTaskById(String taskId) {
        return tasks.get(requireTaskIndex(taskId));
    }

    public void updateTask(Task task) {
        getTaskById(task.getTaskId()).updateDetails(task);
    }

    public void deleteTask(String taskId) {
        tasks.remove(requireTaskIndex(taskId));
    }

    private int requireTaskIndex(String taskId) {
        int index = findTaskIndex(taskId);
        if (index < 0) {
            throw new IllegalArgumentException("Task " + taskId + " was not found.");
        }
        return index;
    }

    private int findTaskIndex(String taskId) {
        for (int index = 0; index < tasks.size(); index++) {
            if (tasks.get(index).getTaskId().equalsIgnoreCase(taskId)) {
                return index;
            }
        }
        return -1;
    }
}
