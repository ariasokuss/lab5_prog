package cli;

import core.CollectionService;
import io.ConsoleOutput;

/**
 * Команда info.
 */
public class InfoCommand implements Command {
    private final CollectionService collectionService;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public InfoCommand(CollectionService collectionService, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "info";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "вывести информацию о коллекции";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        output.println("Тип коллекции: LinkedHashSet");
        output.println("Дата инициализации: " + collectionService.getInitializationDate());
        output.println("Количество элементов: " + collectionService.size());
    }
}
