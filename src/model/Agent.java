package model;

public class Agent {
    private final String agentId;
    private String name;
    private String specialization;
    private String status;
    public Agent(String agentId, String name, String specialization, String status) {
        this.agentId = agentId;
        this.name = name;
        this.specialization = specialization;
        this.status = status;
    }
    public String getAgentId() { return agentId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getStatus() { return status; }
    public void setName(String name) { this.name = name; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setStatus(String status) { this.status = status; }
}
