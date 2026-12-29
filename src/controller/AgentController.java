
package controller;

import model.Agent;
import model.AgentRepository;
import model.TaskRepository;
import java.util.Locale;

public class AgentController {

    private final AgentRepository repository;
    private final TaskRepository taskRepository;

    public AgentController(AgentRepository repository) {
        this(repository, new TaskRepository());
    }

    public AgentController(AgentRepository repository, TaskRepository taskRepository) {
        this.repository = repository;
        this.taskRepository = taskRepository;
    }

    public void createAgent(Agent agent) {
        repository.addAgent(validateAgent(agent));
    }

    public Agent getAgentById(String agentId) {
        return repository.getAgentById(agentId);
    }

    public void updateAgent(Agent agent) {
        repository.updateAgent(validateAgent(agent));
    }

    public void deleteAgent(String agentId) {
        if (taskRepository.hasTasksForAgent(agentId)) {
            throw new IllegalArgumentException(
                "Agent " + agentId + " has assigned tasks. Reassign or delete those tasks first."
            );
        }
        repository.deleteAgent(agentId);
    }

    private Agent validateAgent(Agent agent) {
        String id = agent.getAgentId()
            .trim().toUpperCase(Locale.ROOT);

        String name = agent.getName().trim();

        String specialization =
            agent.getSpecialization().trim();

        String status = agent.getStatus();

        // Required field validation
        if (id.isEmpty() || name.isEmpty()
                || specialization.isEmpty()) {

            throw new IllegalArgumentException(
                "Please complete all required fields."
            );
        }

        // Agent ID validation
        if (!id.matches("A\\d{3}")) {

            throw new IllegalArgumentException(
                "Agent ID must follow the format A001."
            );
        }

        // Status validation
        if (!"Available".equals(status)
                && !"Busy".equals(status)
                && !"Offline".equals(status)) {

            throw new IllegalArgumentException(
                "Please select a valid agent status."
            );
        }

        return new Agent(id, name, specialization, status);
    }
}
