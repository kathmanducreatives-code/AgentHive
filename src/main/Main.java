
package main;

import controller.LoginController;
import model.AgentRepository;
import view.AgentHiveTheme;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            AgentHiveTheme.install();

            AgentRepository repository =
                new AgentRepository();

            LoginController controller =
                new LoginController(repository);

            controller.showLogin();
        });
    }
}
