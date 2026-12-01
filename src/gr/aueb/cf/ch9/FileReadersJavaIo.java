package gr.aueb.cf.ch9;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Demo of file readers in the java.io package.
 */
public class FileReadersJavaIo {

    public static void main(String[] args) {
        File file = new File("C:/tmp/file.txt");

        try {
            bufferedReader(file);
        } catch (IOException e) {
            System.out.println("Κάποιο λάθος συνέβη κατά την ανάγνωση");
        }

    }

    // Scanner is useful for reading primitive types and Strings.

    public static void fileReader(String file) throws IOException {
        try (FileReader fr = new FileReader(file, StandardCharsets.UTF_8)) {
            int ord = 0;    // ordinal value of the character

            while ((ord = fr.read()) != -1) {     // while not EOF
                System.out.print((char) ord);
            }
        } catch (IOException e) {
            System.err.println("Κάποιο λάθος συνέβη κατά την ανάγνωση");
            throw e;
        }
    }

    public static void bufferedReader(File file) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;

            while ((line = br.readLine()) != null) {        // while not EOF
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Κάποιο λάθος συνέβη κατά την ανάγνωση");
            throw e;
        }
    }

    // προτιμάμε τον BufferedReader για καθαρή ανάγνωση γραμμών και τον Scanner για parsing
    public static void scannerReader(File file) throws IOException {
        try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8)) {
            while (scanner.hasNext()) {
                String token = scanner.next();
                // Do something with the token
                System.out.println(token);
            }
        } catch (IOException e) {
            System.err.println("Κάποιο λάθος συνέβη κατά την ανάγνωση");
            throw e;
        }
    }


}
