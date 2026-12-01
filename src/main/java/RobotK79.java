import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class RobotK79 {
    static void main() throws IOException {
        String fileIn = "INPUT.TXT", fileOut = "OUTPUT.TXT";
        String workRobot = Files.readString(Path.of("INPUT.TXT")).trim();
        int result = findStep(workRobot);
        Files.writeString(Path.of("OUTPUT.TXT"), String.valueOf(result));

    }

    public static int findStep(String workRobot) {
        PointLogger logger = new PointLogger();
        PointLogger difPoint = new PointLogger(); // смещение, та же структура
        Point pointCurrent = new Point(0, 0);
        logger.addPoint(0,0); // запишем начальную точку;
        int directionCurrent = 0; // текущее направление
        difPoint.addPoint(0, 1); // клетка вверх
        difPoint.addPoint(1, 0); // клетка вправо
        difPoint.addPoint(0, -1); // клетка вниз
        difPoint.addPoint(-1, -0); // клетка влево
        int kolStep = 0;
        for (char oneStep : workRobot.toCharArray()) {
            if (oneStep == 'R')
                directionCurrent = (directionCurrent + 1) % 4;
            if (oneStep == 'L')
                directionCurrent = (directionCurrent + 3) % 4; // всегда вертимся по часовой стрелке (три поворота)
            if (oneStep == 'S') {
                pointCurrent.setX(pointCurrent.getX()+difPoint.getHistory().get(directionCurrent).getX());
                pointCurrent.setY(pointCurrent.getY()+difPoint.getHistory().get(directionCurrent).getY());
                int index = logger.findFirstIndex(pointCurrent.getX(),pointCurrent.getY());
                /* System.out.println("Шаг "+ (kolStep+1));
                System.out.println("Смещение "+ difPoint.getHistory().get(directionCurrent).toString());
                System.out.println("Текущие координаты "+ pointCurrent.toString());
                System.out.println("index "+ (index));
                logger.printLog(); */
                if (index != -1) return kolStep +1;
                kolStep++;
                logger.addPoint(pointCurrent.getX(),pointCurrent.getY());

            }
        }
        return -1;
    }
}

