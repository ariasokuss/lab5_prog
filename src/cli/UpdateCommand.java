package cli;

import core.CollectionService;
import domain.MusicBand;
import io.ConsoleOutput;
import io.InputState;

/**
 * Команда update.
 */
public class UpdateCommand implements Command {
    private final CollectionService collectionService;
    private final BandInput bandInput;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public UpdateCommand(CollectionService collectionService, InputState inputState, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.bandInput = new BandInput(inputState, output);
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "update";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "обновить элемент по id";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            output.println("Использование: update id");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            output.println("id должен быть числом.");
            return;
        }

        MusicBand oldBand = collectionService.findById(id);
        if (oldBand == null) {
            output.println("Элемент не найден.");
            return;
        }

        MusicBand newBand = bandInput.readUpdatedBand(oldBand);
        collectionService.update(id, newBand);
        output.println("Элемент обновлён.");
    }
}
