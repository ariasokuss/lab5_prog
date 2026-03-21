package cli;

import core.CollectionService;
import io.ConsoleOutput;

/**
 * Команда remove_any_by_description.
 */
public class RemoveAnyByDescriptionCommand implements Command {
    private final CollectionService collectionService;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public RemoveAnyByDescriptionCommand(CollectionService collectionService, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "remove_any_by_description";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "удалить один элемент по description";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        String description = null;
        if (args.length > 0) {
            description = String.join(" ", args);
        }

        boolean removed = collectionService.removeAnyByDescription(description);
        output.println(removed ? "Элемент удалён." : "Элемент не найден.");
    }
}
