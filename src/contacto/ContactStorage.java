package contacto;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ContactStorage {

    private static final String FILE_NAME = "contacts.txt";

    public static void saveToFile(List<Contacto> contacto) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Contacto c : contacto) {
                writer.write(c.toDataString());
                writer.newLine();
            }
            System.out.println("Contactos guardados en " + FILE_NAME);
        } catch (IOException ex) {
            System.out.println("Error al guardar contactos: " + ex.getMessage());
        }
    }
}
