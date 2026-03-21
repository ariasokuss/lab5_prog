import cli.ClearCommand;
import cli.RemoveByIdCommand;
import core.CollectionService;
import io.ConsoleOutput;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

import static org.mockito.Mockito.*;

/**
 * Тесты команд.
 */
public class CommandTest {
    private ConsoleOutput createOutput() {
        return new ConsoleOutput(new OutputStreamWriter(new ByteArrayOutputStream(), StandardCharsets.UTF_8));
    }

    @Test
    void clearCommandCallsServiceTest() {
        CollectionService service = Mockito.mock(CollectionService.class);
        ClearCommand command = new ClearCommand(service, createOutput());

        command.execute(new String[]{});

        verify(service, times(1)).clear();
    }

    @Test
    void removeByIdCommandCallsServiceTest() {
        CollectionService service = Mockito.mock(CollectionService.class);
        RemoveByIdCommand command = new RemoveByIdCommand(service, createOutput());

        command.execute(new String[]{"5"});

        verify(service, times(1)).removeById(5);
    }

    @Test
    void removeByIdWrongArgumentTest() {
        CollectionService service = Mockito.mock(CollectionService.class);
        RemoveByIdCommand command = new RemoveByIdCommand(service, createOutput());

        command.execute(new String[]{"abc"});

        verify(service, never()).removeById(anyInt());
    }

    @Test
    void clearCommandTwoCallsTest() {
        CollectionService service = Mockito.mock(CollectionService.class);
        ClearCommand command = new ClearCommand(service, createOutput());

        command.execute(new String[]{});
        command.execute(new String[]{});

        verify(service, times(2)).clear();
    }
}
