package io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Состояние источников ввода.
 */
public class InputState {
    private final InputSourceStack inputSourceStack;
    private final ScriptInputFactory scriptInputFactory;
    private final ConsoleOutput output;

    /**
     * Конструктор состояния ввода.
     */
    public InputState(ConsoleOutput output) {
        this.output = output;
        this.scriptInputFactory = new ScriptInputFactory();
        InputSource consoleSource = new InputSource(new Scanner(System.in, StandardCharsets.UTF_8.name()), null);
        this.inputSourceStack = new InputSourceStack(consoleSource);
    }

    /**
     * Прочитать строку из текущего источника.
     */
    public String readNextLine(String prompt) {
        while (!inputSourceStack.isEmpty()) {
            if (isConsoleInput()) {
                output.print(prompt);
            }

            InputSource source = inputSourceStack.peek();
            if (source.getScanner().hasNextLine()) {
                return source.getScanner().nextLine();
            }

            if (inputSourceStack.isScriptInput()) {
                String finishedScript = inputSourceStack.closeCurrentScript();
                output.println("Конец выполнения скрипта " + finishedScript);
                continue;
            }

            inputSourceStack.closeConsole();
            return null;
        }

        return null;
    }

    /**
     * Текущий ввод идёт из консоли.
     */
    public boolean isConsoleInput() {
        return inputSourceStack.isConsoleInput();
    }

    /**
     * Текущий ввод идёт из скрипта.
     */
    public boolean isScriptInput() {
        return inputSourceStack.isScriptInput();
    }

    /**
     * Путь текущего скрипта.
     */
    public String getCurrentScriptPath() {
        InputSource source = inputSourceStack.peek();
        return source == null ? null : source.getScriptPath();
    }

    /**
     * Проверка активного скрипта.
     */
    public boolean isScriptRunning(String scriptPath) {
        return inputSourceStack.containsScript(scriptPath);
    }

    /**
     * Подключение нового скрипта как источника ввода.
     */
    public boolean pushScript(String fileName) {
        try {
            InputSource source = scriptInputFactory.create(fileName);
            if (isScriptRunning(source.getScriptPath())) {
                output.println("Скрипт уже выполняется: " + source.getScriptPath());
                source.getScanner().close();
                return false;
            }

            inputSourceStack.push(source);
            return true;
        } catch (IllegalStateException e) {
            output.println(e.getMessage());
            return false;
        } catch (IOException e) {
            output.println("Не удалось получить путь к файлу.");
            return false;
        }
    }
}
