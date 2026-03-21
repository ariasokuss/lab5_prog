package support;

/**
 * Генератор id.
 */
public class IdProvider {
    private static int currentId = 1;
    /**
     * Следующий id.
     */
    public static int nextId() {
        return currentId++;
    }

    /**
     * Установка стартового id.
     */
    public static void init(int maxId) {
        currentId = maxId + 1;
    }
}
