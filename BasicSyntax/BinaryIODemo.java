import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class BinaryIODemo {
    public static void main(String[] args) throws IOException {
        byte[] sourceBytes = { 10, 20, 30, 40, 50 };

        try (InputStream in = new ByteArrayInputStream(sourceBytes);
                ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[16];
            int byteRead;
            while ((byteRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, byteRead);
            }

            byte[] copy = out.toByteArray();
            System.out.println("Coppied bytes count: " + copy.length);
        }
    }
}
