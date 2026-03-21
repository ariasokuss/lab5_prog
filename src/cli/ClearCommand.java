package cli;

import core.CollectionService;
import io.ConsoleOutput;

/**
 * Команда clear.
 */
public class ClearCommand implements Command {
    private final CollectionService collectionService;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public ClearCommand(CollectionService collectionService, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "clear";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "очистить коллекцию";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        collectionService.clear();
        output.println("Коллекция очищена.");
    }
}
