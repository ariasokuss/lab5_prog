package io;

import java.util.Scanner;

/**
 * Один источник ввода.
 */
public class InputSource {
    private final Scanner scanner;
    private final String scriptPath;

    /**
     * Конструктор источника.
     */
    public InputSource(Scanner scanner, String scriptPath) {
        this.scanner = scanner;
        this.scriptPath = scriptPath;
    }

    /**
     * Scanner источника.
     */
    public Scanner getScanner() {
        return scanner;
    }

    /**
     * Путь скрипта.
     */
    public String getScriptPath() {
        return scriptPath;
    }
}
