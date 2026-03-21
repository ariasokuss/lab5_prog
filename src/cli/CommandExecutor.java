package cli;

import java.util.Deque;
import java.util.Map;
import io.ConsoleOutput;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Исполнитель команд.
 */
public class CommandExecutor {
    private static final Logger LOGGER = LogManager.getLogger("application.CommandExecutor");
    private final Map<String, Command> commands;
    private final Deque<String> history;
    private final ConsoleOutput output;

    public CommandExecutor(Map<String, Command> commands, Deque<String> history, ConsoleOutput output) {
        this.commands = commands;
        this.history = history;
        this.output = output;
    }

    public void executeLine(String line) {
        String[] parts = line.split("\\s+");
        String commandName = parts[0];

        String[] commandArgs = new String[Math.max(0, parts.length - 1)];
        for (int i = 1; i < parts.length; i++) {
            commandArgs[i - 1] = parts[i];
        }

        Command command = commands.get(commandName);
        if (command == null) {
            output.println("Неизвестная команда: " + commandName);
            return;
        }

        LOGGER.info(line);
        history.addLast(commandName);
        if (history.size() > 11) {
            history.removeFirst();
        }

        try {
            command.execute(commandArgs);
        } catch (Exception e) {
            output.println("Ошибка выполнения: " + e.getMessage());
        }
    }
}
