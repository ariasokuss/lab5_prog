package cli;

import core.CollectionService;
import domain.MusicBand;
import io.ConsoleOutput;
import io.InputState;

/**
 * Команда add.
 */
public class AddCommand implements Command {
    private final CollectionService collectionService;
    private final BandInput bandInput;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public AddCommand(CollectionService collectionService, InputState inputState, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.bandInput = new BandInput(inputState, output);
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "add";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "добавить новый элемент в коллекцию";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        MusicBand band = bandInput.readNewBand();
        collectionService.add(band);
        output.println("Элемент добавлен. id = " + band.getId());
    }
}
