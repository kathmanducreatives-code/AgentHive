# AgentHive — Multi-Agent Mission Control System

AgentHive is a Java Swing coursework application for Milestone 1. It uses MVC, Apache Ant, and in-memory `ArrayList` repositories. The sample data and administrator credentials are fictional.

## Build and run

Open the coursework folder that contains `build.xml`. With JDK 17 or newer and Apache Ant installed, run:

```sh
ant clean compile
ant run
```

For the packaged application, run:

```sh
ant jar
java -jar build/dist/AgentHive.jar
```

Use the local demo username `admin` and password `1234`. The command center opens after login. Logout returns to the login screen and preserves records for the life of the running application.

## Milestone 1 features

- **Agents:** Register, view, edit, and delete agents. The seed records are **A001 — VEGA**, **A002 — NOVA**, and **A003 — ECHO**. Analytics also shows **PIXEL** and **PULSE** in its demonstration data.
- **Missions:** Create, view, edit, and delete missions. Mission Details shows assigned tasks and their completion progress.
- **Tasks:** Create, view, edit, delete, and reassign tasks using the current mission and agent choices. Assignments use IDs. An agent or mission with assigned tasks must be cleared through reassignment or task deletion before it can be deleted.
- **Overview:** Displays live totals for registered agents, active missions, and pending tasks, plus the overall task completion rate.
- **Demonstration screens:** Execution History, Recycle Bin, and Analytics show sample data.

Records reset when the application exits. Search, sorting, scheduling, and permanent storage are outside this milestone.

## Manual verification

Sign in and check the seed records in Agent Registry. Exercise valid and invalid creates, edits, and confirmed or cancelled deletes in each registry. Assign a task and verify that its agent and mission are protected from deletion, then reassign the task and check the progress and counts on both missions. Finally, log out and sign in again to check that the running application retained the changes.
