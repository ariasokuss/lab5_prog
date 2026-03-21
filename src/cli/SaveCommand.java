package cli;

import core.CollectionService;
import io.ConsoleOutput;
import io.StorageService;

/**
 * Команда save.
 */
public class SaveCommand implements Command {
    private final CollectionService collectionService;
    private final StorageService storageService;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public SaveCommand(CollectionService collectionService, StorageService storageService, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.storageService = storageService;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "save";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "сохранить коллекцию в файл";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        try {
            storageService.save(collectionService.getCollection());
            output.println("Коллекция сохранена.");
        } catch (Exception e) {
            output.println("Ошибка сохранения: " + e.getMessage());
        }
    }
}
