package io;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

/**
 * Стек источников ввода.
 */
public class InputSourceStack {
    private final Deque<InputSource> sourceStack;
    private final Set<String> pathHistory;

    /**
     * Конструктор стека.
     */
    public InputSourceStack(InputSource consoleSource) {
        this.sourceStack = new ArrayDeque<>();
        this.pathHistory = new HashSet<>();
        sourceStack.push(consoleSource);
    }

    /**
     * Текущий источник.
     */
    public InputSource peek() {
        return sourceStack.peek();
    }

    /**
     * Добавить скрипт в стек.
     */
    public void push(InputSource inputSource) {
        sourceStack.push(inputSource);
        if (inputSource.getScriptPath() != null) {
            pathHistory.add(inputSource.getScriptPath());
        }
    }

    /**
     * Режим консоли.
     */
    public boolean isConsoleInput() {
        return sourceStack.size() == 1;
    }

    /**
     * Режим скрипта.
     */
    public boolean isScriptInput() {
        return !isConsoleInput();
    }

    /**
     * Проверка активного скрипта.
     */
    public boolean containsScript(String scriptPath) {
        return pathHistory.contains(scriptPath);
    }

    /**
     * Закрыть текущий скрипт.
     */
    public String closeCurrentScript() {
        if (isConsoleInput()) {
            return null;
        }

        InputSource source = sourceStack.pop();
        source.getScanner().close();
        pathHistory.remove(source.getScriptPath());
        return source.getScriptPath();
    }

    /**
     * Закрыть консольный ввод.
     */
    public void closeConsole() {
        InputSource source = sourceStack.pop();
        source.getScanner().close();
    }

    /**
     * Стек пустой.
     */
    public boolean isEmpty() {
        return sourceStack.isEmpty();
    }
}
