package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class MissionRepository {
    private final ArrayList<Mission> missions = new ArrayList<>();

    public MissionRepository() {
        missions.add(new Mission(
            "M001", "Customer Opportunity Discovery",
            "Identify promising B2B companies and generate actionable customer opportunities.",
            "High", LocalDate.of(2026, 12, 27), "Pending"
        ));
        missions.add(new Mission(
            "M002", "Market Intelligence Review",
            "Review market signals and summarize relevant changes.",
            "Medium", LocalDate.of(2026, 12, 27), "In Progress"
        ));
        missions.add(new Mission(
            "M003", "Weekly Executive Briefing",
            "Summarize the week's findings for the executive team.",
            "Low", LocalDate.of(2026, 12, 27), "Completed"
        ));
    }

    public ArrayList<Mission> getAllMissions() {
        return new ArrayList<>(missions);
    }

    public int getActiveMissionCount() {
        int count = 0;
        for (Mission mission : missions) {
            if ("Pending".equals(mission.getStatus()) || "In Progress".equals(mission.getStatus())) {
                count++;
            }
        }
        return count;
    }

    public void addMission(Mission mission) {
        if (findMissionIndex(mission.getMissionId()) >= 0) {
            throw new IllegalArgumentException("A mission with this ID already exists.");
        }
        missions.add(mission);
    }

    public Mission getMissionById(String missionId) {
        return missions.get(requireMissionIndex(missionId));
    }

    public void updateMission(Mission updatedMission) {
        getMissionById(updatedMission.getMissionId()).updateDetails(updatedMission);
    }

    public void deleteMission(String missionId) {
        missions.remove(requireMissionIndex(missionId));
    }

    private int requireMissionIndex(String missionId) {
        int index = findMissionIndex(missionId);
        if (index < 0) {
            throw new IllegalArgumentException("Mission " + missionId + " was not found.");
        }
        return index;
    }

    private int findMissionIndex(String missionId) {
        for (int index = 0; index < missions.size(); index++) {
            if (missions.get(index).getMissionId().equalsIgnoreCase(missionId)) {
                return index;
            }
        }
        return -1;
    }
}
