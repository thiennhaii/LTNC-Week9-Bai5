package main.java;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.file.Paths;
public class MathUtils {
    private static final Logger logger = LoggerFactory.getLogger(MathUtils.class);

    public int add(int a, int b) {
        logger.info("Thực hiện phép cộng: {} + {}", a, b);
        int result = a + b;
        logger.debug("Kết quả là: {}", result);
        return result;
    }

    public String getLogFilePath(String folder, String filename) {
        return Paths.get(folder, filename).toString();
    }
}