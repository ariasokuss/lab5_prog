package cli;

import domain.Album;
import domain.Coordinates;
import domain.MusicBand;
import domain.MusicGenre;
import io.ConsoleOutput;
import io.InputState;

/**
 * Ввод MusicBand.
 */
public class BandInput {
    private final InputState inputState;
    private final ConsoleOutput output;

    /**
     * Конструктор ввода.
     */
    public BandInput(InputState inputState, ConsoleOutput output) {
        this.inputState = inputState;
        this.output = output;
    }

    /**
     * Чтение нового объекта.
     */
    public MusicBand readNewBand() {
        String name = readNonEmptyString("Введите name: ");
        Integer x = readInt("Введите coordinates.x: ");
        long y = readLong("Введите coordinates.y: ");
        Integer numberOfParticipants = readPositiveInt("Введите numberOfParticipants: ");
        String description = readNullableString("Введите description (пустая строка = null): ");
        MusicGenre genre = readGenre("Введите genre (RAP, POST_ROCK, POST_PUNK) или пустую строку: ");
        Album bestAlbum = readAlbum();

        return new MusicBand(
                name,
                new Coordinates(x, y),
                numberOfParticipants,
                description,
                genre,
                bestAlbum
        );
    }

    /**
     * Чтение обновлённого объекта.
     */
    public MusicBand readUpdatedBand(MusicBand oldBand) {
        String name = readNonEmptyString("Введите name: ");
        Integer x = readInt("Введите coordinates.x: ");
        long y = readLong("Введите coordinates.y: ");
        Integer numberOfParticipants = readPositiveInt("Введите numberOfParticipants: ");
        String description = readNullableString("Введите description (пустая строка = null): ");
        MusicGenre genre = readGenre("Введите genre (RAP, POST_ROCK, POST_PUNK) или пустую строку: ");
        Album bestAlbum = readAlbum();

        return new MusicBand(
                oldBand.getId(),
                name,
                new Coordinates(x, y),
                oldBand.getCreationDate(),
                numberOfParticipants,
                description,
                genre,
                bestAlbum
        );
    }

    private String readLine(String prompt) {
        String line = inputState.readNextLine(prompt);
        if (line == null) {
            throw new IllegalStateException("Источник ввода закончился");
        }

        return line.trim();
    }

    private String readNonEmptyString(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (!line.isEmpty()) {
                return line;
            }
            output.println("Ошибка: строка не может быть пустой.");
        }
    }

    private String readNullableString(String prompt) {
        String line = readLine(prompt);
        return line.isEmpty() ? null : line;
    }

    private Integer readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                output.println("Ошибка: введите целое число.");
            }
        }
    }

    private Integer readPositiveInt(String prompt) {
        while (true) {
            Integer value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            output.println("Ошибка: число должно быть больше 0.");
        }
    }

    private long readLong(String prompt) {
        while (true) {
            try {
                return Long.parseLong(readLine(prompt));
            } catch (NumberFormatException e) {
                output.println("Ошибка: введите long.");
            }
        }
    }

    private Long readPositiveLong(String prompt) {
        while (true) {
            long value = readLong(prompt);
            if (value > 0) {
                return value;
            }
            output.println("Ошибка: число должно быть больше 0.");
        }
    }

    private float readPositiveFloat(String prompt) {
        while (true) {
            try {
                float value = Float.parseFloat(readLine(prompt));
                if (value > 0) {
                    return value;
                }
                output.println("Ошибка: число должно быть больше 0.");
            } catch (NumberFormatException e) {
                output.println("Ошибка: введите float.");
            }
        }
    }

    private MusicGenre readGenre(String prompt) {
        while (true) {
            if (inputState.isConsoleInput()) {
                output.println("Доступные значения genre: RAP, POST_ROCK, POST_PUNK.");
            }
            String line = readLine(prompt);
            if (line.isEmpty()) {
                return null;
            }

            try {
                return MusicGenre.valueOf(line.toUpperCase());
            } catch (IllegalArgumentException e) {
                output.println("Ошибка: допустимые значения RAP, POST_ROCK, POST_PUNK.");
            }
        }
    }

    private Album readAlbum() {
        String name = readLine("Введите bestAlbum.name (пустая строка = null): ");
        if (name.isEmpty()) {
            return null;
        }

        Long length = readPositiveLong("Введите bestAlbum.length: ");
        float sales = readPositiveFloat("Введите bestAlbum.sales: ");

        return new Album(name, length, sales);
    }
}
