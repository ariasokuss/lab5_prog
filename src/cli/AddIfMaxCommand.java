package cli;

import core.CollectionService;
import domain.MusicBand;
import io.ConsoleOutput;
import io.InputState;

/**
 * Команда add_if_max.
 */
public class AddIfMaxCommand implements Command {
    private final CollectionService collectionService;
    private final BandInput bandInput;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public AddIfMaxCommand(CollectionService collectionService, InputState inputState, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.bandInput = new BandInput(inputState, output);
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "add_if_max";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "добавить элемент, если он больше максимального";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        if (args.length > 0) {
            output.println("Команда add_if_max не принимает аргументы.");
            return;
        }

        MusicBand band = bandInput.readNewBand();
        MusicBand max = collectionService.getMax();

        if (max == null || band.compareTo(max) > 0) {
            collectionService.add(band);
            output.println("Элемент добавлен.");
        } else {
            output.println("Элемент не больше максимального.");
        }
    }
}
