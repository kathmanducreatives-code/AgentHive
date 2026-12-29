
package controller;

import model.AgentRepository;
import model.MissionRepository;
import model.TaskRepository;
import view.LoginFrame;
import view.MainFrame;
import java.util.Arrays;

public class LoginController {

    private final AgentRepository repository;
    private final MissionRepository missionRepository = new MissionRepository();
    private final TaskRepository taskRepository = new TaskRepository();
    private LoginFrame loginFrame;

    public LoginController(AgentRepository repository) {
        this.repository = repository;
    }

    public void showLogin() {

        loginFrame = new LoginFrame();

        loginFrame.getLoginButton().addActionListener(e -> {
            handleLogin();
        });

        loginFrame.setVisible(true);
    }

    private void handleLogin() {

        String username = loginFrame.getUsername();
        char[] password = loginFrame.getPassword();

        try {

            if (username.isEmpty() || password.length == 0) {

                loginFrame.showError(
                    "Please enter your username and password."
                );

                return;
            }

            // Local demonstration credentials only
            boolean valid = username.equals("admin")
                && Arrays.equals(
                    password,
                    new char[]{'1', '2', '3', '4'}
                );

            if (valid) {

                loginFrame.dispose();

                MainFrame mainFrame = new MainFrame(
                    repository, missionRepository, taskRepository, this::showLogin
                );

                mainFrame.setVisible(true);

            } else {

                loginFrame.showError(
                    "Invalid username or password."
                );

                loginFrame.clearPassword();
            }

        } finally {
            Arrays.fill(password, '\0');
        }
    }
}
