import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PointLogger {
    private final List<Point> log;

    public PointLogger() {
        this.log = new ArrayList<>();
    }

    public void addPoint(Point point) {
        if (point != null) {
            log.add(point);
        }
    }

    public void addPoint(int x, int y) {
        log.add(new Point(x, y));
    }

    // Поиск индекса первого вхождения по координатам x и y (вернет -1, если точки нет)
    public int findFirstIndex(int x, int y) {

        return log.indexOf(new Point(x, y));
    }

    public List<Point> getHistory() {
        return Collections.unmodifiableList(log);
    }


    public void printLog() {
        System.out.println("=== Лог точек ===");
        for (int i = 0; i < log.size(); i++) {
            System.out.println((i + 1) + ". " + log.get(i));
        }
    }


}
