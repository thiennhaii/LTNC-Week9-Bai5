package test.java;
import main.java.MathUtils;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.nio.file.Paths;
public class MathUtilsTest {

    @Test
    public void testAdd() {
        MathUtils mathUtils = new MathUtils();
        int sum = mathUtils.add(16, 4);
        assertEquals(20, sum, "16 + 4 phải bằng 20");
    }

    @Test
    void testGetLogFilePath() {
        MathUtils mathUtils = new MathUtils();
        String actualPath = mathUtils.getLogFilePath("logs", "app.log");

        // Expected path uses Paths.get to automatically match the OS separator
        String expectedPath = Paths.get("logs", "app.log").toString();

        assertEquals(expectedPath, actualPath, "Đường dẫn phải tương thích đa hệ điều hành");
    }
}