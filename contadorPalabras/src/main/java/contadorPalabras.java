import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class contadorPalabras {
    public static void main(String[] args) {
        int wordCount = 0;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Divide la línea en palabras usando espacios como delimitador
                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) { // Ignora líneas vacías
                    wordCount += words.length;
                }
            }
            System.out.println("Total de palabras: " + wordCount);
        } catch (IOException e) {
            System.err.println("Error al leer la entrada estándar: " + e.getMessage());
            System.exit(1);
        }
    }
}
