package gr.aueb.cf.ch9;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Demo of java.nio.file package.
 */
public class NioReadWrite {

    public static void main(String[] args) {
        Path source = Path.of("C:/tmp/logo.png");
        Path target = Path.of("C:/tmp/logo-copy.png");
        Path txtFd = Path.of("C:/tmp/file11.txt");

        try {
            textWriter(txtFd);
            textReader(txtFd);
            binaryReadWrite(source, target);
        } catch (IOException e) {
            System.out.println("Κάποιο λάθος συνέβη.");
        }
    }

    public static void textWriter(Path path) throws IOException {
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        // Η εντολή Files.createDirectories(path.getParent());
        // δημιουργεί όλους τους γονικούς φακέλους (συμπεριλαμβανομένων τυχόν ενδιάμεσων
        // φακέλων που δεν υπάρχουν ακόμη) που βρίσκονται πάνω από το path, ώστε να είναι
        // έτοιμη η διαδρομή για τη δημιουργία ή εγγραφή ενός αρχείου.
        Files.writeString(
                path,
                "Hello Coding Factory!\n",
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
//                StandardOpenOption.WRITE,
//                StandardOpenOption.TRUNCATE_EXISTING
        );
    }

    public static void textReader(Path path) throws IOException {
        String text = Files.readString(                             // Functional Programming
                path,
                StandardCharsets.UTF_8
        );
        System.out.println(text);
    }

    public static void binaryReadWrite(Path source, Path target) throws IOException {
        try (var sourceStream = Files.newInputStream(source);
             var targetStream = Files.newOutputStream(target);) {
            sourceStream.transferTo(targetStream);      // efficient, streaming σε chunks
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }
}
