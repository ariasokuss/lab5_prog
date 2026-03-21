package cli;

import core.CollectionService;
import io.ConsoleOutput;
import io.InputState;
import io.StorageService;

import java.util.ArrayDeque;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Основная логика запуска приложения.
 */
public class ConsoleApplication {

    /**
     * Запуск приложения.
     */
    public void run() {
        ConsoleOutput output = new ConsoleOutput(new OutputStreamWriter(System.out, StandardCharsets.UTF_8));
        InputState inputState = new InputState(output);

        CollectionService collectionService = new CollectionService();
        StorageService storageService = createStorageService(output);
        if (storageService == null) {
            return;
        }

        loadCollection(collectionService, storageService, output);

        ConsoleState consoleState = new ConsoleState();
        Deque<String> history = new ArrayDeque<>();
        Map<String, Command> commands = createCommands(
                collectionService,
                storageService,
                inputState,
                consoleState,
                history,
                output
        );

        CommandExecutor executor = new CommandExecutor(commands, history, output);
        ConsoleRunner runner = new ConsoleRunner(inputState, consoleState, executor, output);
        runner.run();

        output.println("Выход из программы.");
    }

    private StorageService createStorageService(ConsoleOutput output) {
        try {
            return new StorageService(output);
        } catch (Exception e) {
            output.println(e.getMessage());
            return null;
        }
    }

    private void loadCollection(CollectionService collectionService, StorageService storageService, ConsoleOutput output) {
        try {
            collectionService.loadInitial(storageService.load());
            output.println("Загружено элементов: " + collectionService.size());
            output.println("Файл: " + storageService.getFileName());
        } catch (Exception e) {
            output.println("Не удалось загрузить коллекцию: " + e.getMessage());
            output.println("Программа продолжит работу с пустой коллекцией.");
        }
    }

    private Map<String, Command> createCommands(CollectionService collectionService,
                                                StorageService storageService,
                                                InputState inputState,
                                                ConsoleState consoleState,
                                                Deque<String> history,
                                                ConsoleOutput output) {
        Map<String, Command> commands = new LinkedHashMap<>();

        commands.put("help", new HelpCommand(commands, output));
        commands.put("info", new InfoCommand(collectionService, output));
        commands.put("show", new ShowCommand(collectionService, output));
        commands.put("add", new AddCommand(collectionService, inputState, output));
        commands.put("update", new UpdateCommand(collectionService, inputState, output));
        commands.put("remove_by_id", new RemoveByIdCommand(collectionService, output));
        commands.put("clear", new ClearCommand(collectionService, output));
        commands.put("save", new SaveCommand(collectionService, storageService, output));
        commands.put("execute_script", new ExecuteScriptCommand(inputState, output));
        commands.put("exit", new ExitCommand(consoleState));
        commands.put("add_if_max", new AddIfMaxCommand(collectionService, inputState, output));
        commands.put("add_if_min", new AddIfMinCommand(collectionService, inputState, output));
        commands.put("history", new HistoryCommand(history, output));
        commands.put("remove_any_by_description", new RemoveAnyByDescriptionCommand(collectionService, output));
        commands.put("min_by_number_of_participants", new MinByNumberOfParticipantsCommand(collectionService, output));
        commands.put("filter_less_than_genre", new FilterLessThanGenreCommand(collectionService, output));

        return commands;
    }
}
