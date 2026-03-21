package domain;

import support.IdProvider;

import java.util.Date;
import java.util.Objects;

/**
 * Музыкальная группа.
 */
public class MusicBand implements Comparable<MusicBand> {
    private Integer id;
    private String name;
    private Coordinates coordinates;
    private Date creationDate;
    private Integer numberOfParticipants;
    private String description;
    private MusicGenre genre;
    private Album bestAlbum;

    /**
     * Конструктор нового объекта.
     */
    public MusicBand(String name,
                     Coordinates coordinates,
                     Integer numberOfParticipants,
                     String description,
                     MusicGenre genre,
                     Album bestAlbum) {
        validateName(name);
        validateCoordinates(coordinates);
        validateParticipants(numberOfParticipants);

        this.id = IdProvider.nextId();
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = new Date();
        this.numberOfParticipants = numberOfParticipants;
        this.description = description;
        this.genre = genre;
        this.bestAlbum = bestAlbum;
    }

    /**
     * Конструктор для загрузки из файла.
     */
    public MusicBand(Integer id,
                     String name,
                     Coordinates coordinates,
                     Date creationDate,
                     Integer numberOfParticipants,
                     String description,
                     MusicGenre genre,
                     Album bestAlbum) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("id должен быть > 0");
        }
        validateName(name);
        validateCoordinates(coordinates);
        if (creationDate == null) {
            throw new IllegalArgumentException("creationDate не может быть null");
        }
        validateParticipants(numberOfParticipants);

        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.numberOfParticipants = numberOfParticipants;
        this.description = description;
        this.genre = genre;
        this.bestAlbum = bestAlbum;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name не может быть пустым");
        }
    }

    private void validateCoordinates(Coordinates coordinates) {
        if (coordinates == null) {
            throw new IllegalArgumentException("coordinates не может быть null");
        }
    }

    private void validateParticipants(Integer numberOfParticipants) {
        if (numberOfParticipants == null || numberOfParticipants <= 0) {
            throw new IllegalArgumentException("numberOfParticipants должен быть > 0");
        }
    }

    /**
     * Id.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Название.
     */
    public String getName() {
        return name;
    }

    /**
     * Координаты.
     */
    public Coordinates getCoordinates() {
        return coordinates;
    }

    /**
     * Дата создания.
     */
    public Date getCreationDate() {
        return creationDate;
    }

    /**
     * Количество участников.
     */
    public Integer getNumberOfParticipants() {
        return numberOfParticipants;
    }

    /**
     * Описание.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Жанр.
     */
    public MusicGenre getGenre() {
        return genre;
    }

    /**
     * Лучший альбом.
     */
    public Album getBestAlbum() {
        return bestAlbum;
    }

    @Override
    public int compareTo(MusicBand other) {
        return this.numberOfParticipants.compareTo(other.numberOfParticipants);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MusicBand)) return false;
        MusicBand that = (MusicBand) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "MusicBand{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", coordinates=" + coordinates +
                ", creationDate=" + creationDate +
                ", numberOfParticipants=" + numberOfParticipants +
                ", description='" + description + '\'' +
                ", genre=" + genre +
                ", bestAlbum=" + bestAlbum +
                '}';
    }
}