import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        // 1. Проверка на сравнение с самим собой
        if (this == o) return true;

        // 2. Проверка на null и совпадение классов
        if (o == null || getClass() != o.getClass()) return false;

        // 3. Приведение типа (распаковка)
        Point point = (Point) o;

        // 4. Сравнение самих данных (координат)
        return x == point.x && y == point.y;
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}