package cli;

import core.CollectionService;
import domain.MusicBand;
import io.ConsoleOutput;
import io.InputState;

/**
 * Команда add_if_min.
 */
public class AddIfMinCommand implements Command {
    private final CollectionService collectionService;
    private final BandInput bandInput;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public AddIfMinCommand(CollectionService collectionService, InputState inputState, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.bandInput = new BandInput(inputState, output);
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "add_if_min";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "добавить элемент, если он меньше минимального";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        if (args.length > 0) {
            output.println("Команда add_if_min не принимает аргументы.");
            return;
        }

        MusicBand band = bandInput.readNewBand();
        MusicBand min = collectionService.getMin();

        if (min == null || band.compareTo(min) < 0) {
            collectionService.add(band);
            output.println("Элемент добавлен.");
        } else {
            output.println("Элемент не меньше минимального.");
        }
    }
}
