package cli;

import io.ConsoleOutput;
import java.util.Map;

/**
 * Команда help.
 */
public class HelpCommand implements Command {
    private final Map<String, Command> commands;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public HelpCommand(Map<String, Command> commands, ConsoleOutput output) {
        this.commands = commands;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "help";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "вывести справку по доступным командам";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        for (Command command : commands.values()) {
            output.println(command.getName() + " : " + command.getDescription());
        }
    }
}
