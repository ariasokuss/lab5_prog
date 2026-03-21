package cli;

import io.ConsoleOutput;
import io.InputState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Команда execute_script.
 */
public class ExecuteScriptCommand implements Command {
    private static final Logger LOGGER = LogManager.getLogger("application.ExecuteScriptCommand");
    private final InputState inputState;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public ExecuteScriptCommand(InputState inputState, ConsoleOutput output) {
        this.inputState = inputState;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "execute_script";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "считать и исполнить скрипт из указанного файла";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            output.println("Использование: execute_script file_name");
            return;
        }

        if (inputState.pushScript(args[0])) {
            LOGGER.info("Подключен скрипт {}", inputState.getCurrentScriptPath());
        }
    }
}
