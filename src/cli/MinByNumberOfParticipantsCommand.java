package cli;

import core.CollectionService;
import domain.MusicBand;
import io.ConsoleOutput;

/**
 * Команда min_by_number_of_participants.
 */
public class MinByNumberOfParticipantsCommand implements Command {
    private final CollectionService collectionService;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public MinByNumberOfParticipantsCommand(CollectionService collectionService, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "min_by_number_of_participants";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "вывести элемент с минимальным numberOfParticipants";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        MusicBand band = collectionService.minByNumberOfParticipants();
        if (band == null) {
            output.println("Коллекция пуста.");
        } else {
            output.println(band);
        }
    }
}
