import java.io.File;

import cli.ConsoleApplication;
import org.apache.logging.log4j.LogManager;

/**
 * Точка входа в приложение.
 */

public class Main {
    static {
        String configPath = new File("log4j2.xml").getAbsolutePath();
        System.setProperty("log4j.configurationFile", configPath);
        LogManager.getLogger("application.Main");
    }

    public static void main(String[] args) {
        ConsoleApplication application = new ConsoleApplication();
        application.run();
    }
}
