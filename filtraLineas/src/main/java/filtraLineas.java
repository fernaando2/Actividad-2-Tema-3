import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class filtraLineas {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.length() > 20) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer la entrada estándar: " + e.getMessage());
            System.exit(1);
        }
    }
}
