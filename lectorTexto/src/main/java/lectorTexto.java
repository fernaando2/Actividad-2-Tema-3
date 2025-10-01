import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class lectorTexto {
    public static void main(String[] args) {
        String fileName = "C:\\Users\\FERNA\\Desktop\\Primer Trimestre\\PSP\\LectorTexto\\entrada.txt";  // Ruta absoluta a entrada.txt
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error: El archivo " + fileName + " no existe o no se puede leer.");
            System.exit(1);
        }
    }
}
