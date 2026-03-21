package cli;

import io.ConsoleOutput;
import io.InputState;

/**
 * Основной цикл чтения команд.
 */
public class ConsoleRunner {
    private final InputState inputState;
    private final ConsoleState consoleState;
    private final CommandExecutor executor;
    private final ConsoleOutput output;

    public ConsoleRunner(InputState inputState, ConsoleState consoleState, CommandExecutor executor, ConsoleOutput output) {
        this.inputState = inputState;
        this.consoleState = consoleState;
        this.executor = executor;
        this.output = output;
    }

    public void run() {
        while (consoleState.isRunning()) {
            String line = inputState.readNextLine("> ");
            if (line == null) {
                break;
            }

            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            if (inputState.isScriptInput()) {
                output.println("> " + line);
            }

            executor.executeLine(line);
        }
    }
}
