package cli;

import core.CollectionService;
import domain.MusicBand;
import domain.MusicGenre;
import io.ConsoleOutput;

import java.util.LinkedHashSet;

/**
 * Команда filter_less_than_genre.
 */
public class FilterLessThanGenreCommand implements Command {
    private final CollectionService collectionService;
    private final ConsoleOutput output;

    /**
     * Конструктор команды.
     */
    public FilterLessThanGenreCommand(CollectionService collectionService, ConsoleOutput output) {
        this.collectionService = collectionService;
        this.output = output;
    }

    /**
     * Имя команды.
     */
    @Override
    public String getName() {
        return "filter_less_than_genre";
    }

    /**
     * Описание команды.
     */
    @Override
    public String getDescription() {
        return "вывести элементы, genre которых меньше заданного";
    }

    /**
     * Выполнение команды.
     */
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            output.println("Использование: filter_less_than_genre genre");
            return;
        }

        try {
            MusicGenre genre = MusicGenre.valueOf(args[0].toUpperCase());
            LinkedHashSet<MusicBand> result = collectionService.filterLessThanGenre(genre);

            if (result.isEmpty()) {
                output.println("Подходящих элементов нет.");
                return;
            }

            for (MusicBand band : result) {
                output.println(band);
            }
        } catch (IllegalArgumentException e) {
            output.println("Допустимые значения: RAP, POST_ROCK, POST_PUNK.");
        }
    }
}
