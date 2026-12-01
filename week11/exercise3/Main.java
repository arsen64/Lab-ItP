import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String inputPath = args.length > 0 ? args[0] : "input.txt";
        String outputPath = args.length > 1 ? args[1] : "output.txt";
        copyFile(inputPath, outputPath);
    }

    static void copyFile(String inputPath, String outputPath) {
        try (FileInputStream in = new FileInputStream(inputPath)) {
            copy(in, outputPath);
        } catch (FileNotFoundException e) {
            if (!new File(inputPath).exists()) {
                System.out.println("Error: the input file '" + inputPath + "' does not exist");
            } else {
                System.out.println("Error: the input file '" + inputPath + "' can not be opened ("
                        + e.getMessage() + ")");
            }
        } catch (IOException e) {
            System.out.println("Error while reading '" + inputPath + "': " + e.getMessage());
        }
    }

    private static void copy(FileInputStream in, String outputPath) {
        try (FileOutputStream out = new FileOutputStream(outputPath)) {
            byte[] buffer = new byte[4096];
            int length;
            while ((length = in.read(buffer)) != -1) {
                out.write(buffer, 0, length);
            }
            System.out.println("Copied to '" + outputPath + "'");
        } catch (FileNotFoundException e) {
            System.out.println("Error: no write permission for '" + outputPath + "' or the path is wrong ("
                    + e.getMessage() + ")");
        } catch (IOException e) {
            System.out.println("Error while writing '" + outputPath + "': " + e.getMessage());
        }
    }
}
