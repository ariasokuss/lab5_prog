package domain;

/**
 * Координаты.
 */
public class Coordinates {
    private Integer x;
    private long y;

    /**
     * Конструктор координат.
     */
    public Coordinates(Integer x, long y) {
        if (x == null) {
            throw new IllegalArgumentException("x не может быть null");
        }
        this.x = x;
        this.y = y;
    }

    /**
     * X.
     */
    public Integer getX() {
        return x;
    }

    /**
     * Y.
     */
    public long getY() {
        return y;
    }

    @Override
    public String toString() {
        return "Coordinates{x=" + x + ", y=" + y + "}";
    }
}