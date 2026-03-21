package core;

import domain.MusicBand;
import domain.MusicGenre;

import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.LinkedHashSet;

/**
 * Работа с коллекцией.
 */
public class CollectionService {
    private final LinkedHashSet<MusicBand> collection = new LinkedHashSet<>();
    private final LocalDateTime initializationDate = LocalDateTime.now();

    /**
     * Загрузка стартовой коллекции.
     */
    public void loadInitial(LinkedHashSet<MusicBand> bands) {
        collection.clear();
        if (bands != null) {
            collection.addAll(bands);
        }
    }

    /**
     * Добавление элемента.
     */
    public boolean add(MusicBand band) {
        return collection.add(band);
    }

    /**
     * Поиск по id.
     */
    public MusicBand findById(int id) {
        for (MusicBand band : collection) {
            if (band.getId() == id) {
                return band;
            }
        }
        return null;
    }

    /**
     * Обновление по id.
     */
    public boolean update(int id, MusicBand newBand) {
        MusicBand oldBand = findById(id);
        if (oldBand == null) {
            return false;
        }
        collection.remove(oldBand);
        collection.add(newBand);
        return true;
    }

    /**
     * Удаление по id.
     */
    public boolean removeById(int id) {
        MusicBand band = findById(id);
        if (band == null) {
            return false;
        }
        return collection.remove(band);
    }

    /**
     * Очистка коллекции.
     */
    public void clear() {
        collection.clear();
    }

    /**
     * Размер коллекции.
     */
    public int size() {
        return collection.size();
    }

    /**
     * Коллекция.
     */
    public LinkedHashSet<MusicBand> getCollection() {
        return collection;
    }

    /**
     * Дата инициализации.
     */
    public LocalDateTime getInitializationDate() {
        return initializationDate;
    }

    /**
     * Максимальный элемент.
     */
    public MusicBand getMax() {
        MusicBand max = null;
        for (MusicBand band : collection) {
            if (max == null || band.compareTo(max) > 0) {
                max = band;
            }
        }
        return max;
    }

    /**
     * Минимальный элемент.
     */
    public MusicBand getMin() {
        MusicBand min = null;
        for (MusicBand band : collection) {
            if (min == null || band.compareTo(min) < 0) {
                min = band;
            }
        }
        return min;
    }

    /**
     * Удаление по description.
     */
    public boolean removeAnyByDescription(String description) {
        Iterator<MusicBand> iterator = collection.iterator();

        while (iterator.hasNext()) {
            MusicBand band = iterator.next();

            if (description == null) {
                if (band.getDescription() == null) {
                    iterator.remove();
                    return true;
                }
            } else if (description.equals(band.getDescription())) {
                iterator.remove();
                return true;
            }
        }

        return false;
    }

    /**
     * Минимум по количеству участников.
     */
    public MusicBand minByNumberOfParticipants() {
        MusicBand result = null;
        for (MusicBand band : collection) {
            if (result == null ||
                    band.getNumberOfParticipants() < result.getNumberOfParticipants()) {
                result = band;
            }
        }
        return result;
    }

    /**
     * Фильтр по жанру.
     */
    public LinkedHashSet<MusicBand> filterLessThanGenre(MusicGenre genre) {
        LinkedHashSet<MusicBand> result = new LinkedHashSet<>();

        for (MusicBand band : collection) {
            if (band.getGenre() != null && band.getGenre().compareTo(genre) < 0) {
                result.add(band);
            }
        }

        return result;
    }
}