package cli;

/**
 * Интерфейс команды.
 */
public interface Command {

    /**
     * Имя команды.
     */
    String getName();

    /**
     * Описание команды.
     */
    String getDescription();

    /**
     * Выполнение команды.
     */
    void execute(String[] args);
}