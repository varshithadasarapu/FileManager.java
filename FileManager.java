import java.io.*;
import java.nio.file.*;

public class FileManager {

    public static void copyFile(String sourcePath, String destPath) throws IOException {
        Files.copy(Paths.get(sourcePath), Paths.get(destPath), StandardCopyOption.REPLACE_EXISTING);
    }

    public static void moveFile(String sourcePath, String destPath) throws IOException {
        Files.move(Paths.get(sourcePath), Paths.get(destPath), StandardCopyOption.REPLACE_EXISTING);
    }

    public static void deleteFile(String path) throws IOException {
        Files.deleteIfExists(Paths.get(path));
    }

    public static void main(String[] args) {
        try {
            // Example usage
            copyFile("test.txt", "copy_test.txt");
            moveFile("copy_test.txt", "moved_test.txt");
            deleteFile("moved_test.txt");
            System.out.println("File operations completed.");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
