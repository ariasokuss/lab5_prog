package cli;

import core.CollectionService;
import domain.MusicBand;
import io.ConsoleOutput;

/**
 * Команда show.
 */
public class ShowCommand implements Command {
    private final CollectionService collectionService;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public ShowCommand(CollectionService collectionService, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "show";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "вывести все элементы коллекции";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        if (collectionService.getCollection().isEmpty()) {
            output.println("Коллекция пуста.");
            return;
        }

        for (MusicBand band : collectionService.getCollection()) {
            output.println(band);
        }
    }
}
