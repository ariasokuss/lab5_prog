package io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Создание источника ввода из файла.
 */
public class ScriptInputFactory {

    /**
     * Создать источник из файла.
     */
    public InputSource create(String fileName) throws IOException {
        File file = new File(fileName);

        if (!file.exists()) {
            throw new IllegalStateException("Файл не найден.");
        }

        if (!file.canRead()) {
            throw new IllegalStateException("Нет прав на чтение файла.");
        }

        String scriptPath = file.getCanonicalPath();

        try {
            Scanner scanner = new Scanner(file, StandardCharsets.UTF_8.name());
            return new InputSource(scanner, scriptPath);
        } catch (FileNotFoundException e) {
            throw new IllegalStateException("Файл не найден.");
        }
    }
}
