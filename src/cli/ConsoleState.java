package cli;

/**
 * Состояние работы консоли.
 */
public class ConsoleState {
    private boolean running = true;

    public boolean isRunning() {
        return running;
    }

    public void stop() {
        running = false;
    }
}
