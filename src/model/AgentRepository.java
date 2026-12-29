
package model;

import java.util.ArrayList;

public class AgentRepository {

    private final ArrayList<Agent> agents = new ArrayList<>();

    public AgentRepository() {

        agents.add(new Agent(
            "A001", "VEGA",
            "Business Intelligence", "Available"
        ));

        agents.add(new Agent(
            "A002", "NOVA",
            "Lead Discovery", "Available"
        ));

        agents.add(new Agent(
            "A003", "ECHO",
            "Signal Research", "Available"
        ));
    }

    // Read all agents
    public ArrayList<Agent> getAllAgents() {
        return new ArrayList<>(agents);
    }

    // Count registered agents
    public int getTotalAgents() {
        return agents.size();
    }

    // Create a new agent
    public void addAgent(Agent agent) {
        if (findAgentIndex(agent.getAgentId()) >= 0) {
            throw new IllegalArgumentException(
                "An agent with this ID already exists."
            );
        }

        agents.add(agent);
    }

    public Agent getAgentById(String agentId) {
        return agents.get(requireAgentIndex(agentId));
    }

    public void updateAgent(Agent updatedAgent) {
        Agent existingAgent = getAgentById(updatedAgent.getAgentId());
        existingAgent.setName(updatedAgent.getName());
        existingAgent.setSpecialization(updatedAgent.getSpecialization());
        existingAgent.setStatus(updatedAgent.getStatus());
    }

    public void deleteAgent(String agentId) {
        agents.remove(requireAgentIndex(agentId));
    }

    private int requireAgentIndex(String agentId) {
        int index = findAgentIndex(agentId);
        if (index < 0) {
            throw new IllegalArgumentException(
                "Agent " + agentId + " was not found."
            );
        }
        return index;
    }

    private int findAgentIndex(String agentId) {
        for (int index = 0; index < agents.size(); index++) {
            if (agents.get(index).getAgentId().equalsIgnoreCase(agentId)) {
                return index;
            }
        }
        return -1;
    }
}
