package domain;

/**
 * Альбом группы.
 */
public class Album {
    private String name;
    private Long length;
    private float sales;

    /**
     * Конструктор альбома.
     */
    public Album(String name, Long length, float sales) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name не может быть пустым");
        }
        if (length == null || length <= 0) {
            throw new IllegalArgumentException("length должен быть > 0");
        }
        if (sales <= 0) {
            throw new IllegalArgumentException("sales должен быть > 0");
        }

        this.name = name;
        this.length = length;
        this.sales = sales;
    }

    /**
     * Название.
     */
    public String getName() {
        return name;
    }

    /**
     * Длина.
     */
    public Long getLength() {
        return length;
    }

    /**
     * Продажи.
     */
    public float getSales() {
        return sales;
    }

    @Override
    public String toString() {
        return "Album{name='" + name + "', length=" + length + ", sales=" + sales + "}";
    }
}