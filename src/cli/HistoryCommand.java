package cli;

import io.ConsoleOutput;
import java.util.Deque;

/**
 * Команда history.
 */
public class HistoryCommand implements Command {
    private final Deque<String> history;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public HistoryCommand(Deque<String> history, ConsoleOutput output) {
        this.history = history;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "history";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "вывести последние 11 команд";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        if (history.isEmpty()) {
            output.println("История пуста.");
            return;
        }

        for (String command : history) {
            output.println(command);
        }
    }
}
