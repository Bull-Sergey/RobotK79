import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RobotK79Test {

    @Test
    void testSquareLoopReturnsToStart() {
        // Квадрат: 4 шага приводят обратно в (0, 0)
        assertEquals(4, RobotK79.findStep("SRSRSRS"));
        assertEquals(4, RobotK79.findStep("SLSLSLS"));
    }

    @Test
    void testStepBackImmediately() {
        // Шаг вперёд, разворот на 180 градусов, шаг назад
        assertEquals(2, RobotK79.findStep("SRRS"));
        assertEquals(2, RobotK79.findStep("SLLS"));
    }

    @Test
    void testCrossPathNotAtOrigin() {
        // Пересечение пути не в начальной точке (0,0), а в (0,1)
        // (0,0) -> (0,1) -> (1,1) -> (1,2) -> (0,2) -> (0,1) [5-й шаг]
        assertEquals(5, RobotK79.findStep("SRSLSLSLS"));
    }

    @Test
    void testNoRepeatPath() {
        // Прямая линия и зигзаг без пересечений
        assertEquals(-1, RobotK79.findStep("SSSSS"));
        assertEquals(-1, RobotK79.findStep("SRSLSRSLS"));
    }

    @Test
    void testOnlyTurnsWithoutSteps() {
        // Только повороты на месте — шагов (S) не было, повторного захода на клетку нет
        assertEquals(-1, RobotK79.findStep("LLLLRRRR"));
    }

    @Test
    void testSingleCommand() {
        assertEquals(-1, RobotK79.findStep("S"));
        assertEquals(-1, RobotK79.findStep("L"));
        assertEquals(-1, RobotK79.findStep("R"));
    }

    @Test
    void testExtraCommandsAfterCollisionAreIgnored() {
        // После возврата на 2-м шаге остальные команды не должны влиять на ответ
        assertEquals(2, RobotK79.findStep("SRRSSSSSS"));
    }

    @Test
    void testFileInputOutput(@TempDir Path tempDir) throws IOException {
        // Проверка работы с файлами (на примере логики чтения/записи)
        Path input = tempDir.resolve("INPUT.TXT");
        Path output = tempDir.resolve("OUTPUT.TXT");

        Files.writeString(input, "SSLSLSLSSRSRS\n");
        String commands = Files.readString(input).trim();
        int ans = RobotK79.findStep(commands);
        Files.writeString(output, String.valueOf(ans));

        assertEquals("5", Files.readString(output));
    }
}