package cli;

/**
 * Команда exit.
 */
public class ExitCommand implements Command {
    private final ConsoleState consoleState;

    /**
     * Конструктор команды.
     */
    public ExitCommand(ConsoleState consoleState) {
        this.consoleState = consoleState;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "exit";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "завершить программу";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        consoleState.stop();
    }
}
