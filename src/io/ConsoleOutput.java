package io;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;

/**
 * Вывод текста в консоль.
 */
public class ConsoleOutput {
    private final BufferedWriter writer;

    /**
     * Конструктор вывода.
     */
    public ConsoleOutput(Writer writer) {
        this.writer = new BufferedWriter(writer);
    }

    /**
     * Печать текста без перевода строки.
     */
    public void print(String text) {
        write(text);
        flush();
    }

    /**
     * Печать строки.
     */
    public void println(String text) {
        write(text);
        write(System.lineSeparator());
        flush();
    }

    /**
     * Печать объекта.
     */
    public void println(Object object) {
        println(String.valueOf(object));
    }

    private void write(String text) {
        try {
            writer.write(text);
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось вывести текст.", e);
        }
    }

    private void flush() {
        try {
            writer.flush();
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось отправить вывод в консоль.", e);
        }
    }
}
