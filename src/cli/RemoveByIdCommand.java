package cli;

import core.CollectionService;
import io.ConsoleOutput;

/**
 * Команда remove_by_id.
 */
public class RemoveByIdCommand implements Command {
    private final CollectionService collectionService;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public RemoveByIdCommand(CollectionService collectionService, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "remove_by_id";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "удалить элемент по id";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            output.println("Использование: remove_by_id id");
            return;
        }

        try {
            int id = Integer.parseInt(args[0]);
            boolean removed = collectionService.removeById(id);
            output.println(removed ? "Элемент удалён." : "Элемент не найден.");
        } catch (NumberFormatException e) {
            output.println("id должен быть числом.");
        }
    }
}
