package cli;

import io.InputState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Подключение скрипта к общему потоку ввода.
 */
public class ScriptReader {
    private static final Logger LOGGER = LogManager.getLogger("application.ScriptReader");
    private final InputState inputState;

    public ScriptReader(InputState inputState) {
        this.inputState = inputState;
    }

    public void executeScript(String fileName) {
        if (inputState.pushScript(fileName)) {
            LOGGER.info("Подключен скрипт {}", inputState.getCurrentScriptPath());
        }
    }
}
