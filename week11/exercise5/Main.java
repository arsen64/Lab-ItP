import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String[] files = args.length > 0 ? args : new String[] {
            "inputs/ok.txt", "inputs/zero.txt", "inputs/text.txt", "inputs/one_number.txt", "inputs/missing.txt"
        };

        try {
            processAll(files);
            System.out.println("All the files were processed without errors");
        } catch (Exception e) {
            System.out.println();
            System.out.println(e.getMessage());
            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println("  suppressed: " + suppressed);
            }
        }
    }

    static void processAll(String[] files) throws Exception {
        Exception common = new Exception("Some files were not processed");
        for (String file : files) {
            try {
                divideFromFile(file);
            } catch (FileNotFoundException e) {
                System.out.println("Error: the file '" + file + "' was not found");
                common.addSuppressed(e);
            } catch (NumberFormatException e) {
                System.out.println("Error: the file '" + file + "' must contain two integers");
                common.addSuppressed(e);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: the file '" + file + "' has only one integer");
                common.addSuppressed(e);
            } catch (ArithmeticException e) {
                System.out.println("Error: division by zero in the file '" + file + "'");
                common.addSuppressed(e);
            } catch (IOException e) {
                System.out.println("Error while reading '" + file + "': " + e.getMessage());
                common.addSuppressed(e);
            }
        }
        if (common.getSuppressed().length > 0) {
            throw common;
        }
    }

    static void divideFromFile(String path) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line = reader.readLine();
            if (line == null) {
                throw new IOException("the file is empty");
            }
            String[] parts = line.trim().split("\\s+");
            int first = Integer.parseInt(parts[0]);
            int second = Integer.parseInt(parts[1]);
            System.out.println(path + ": " + first + " / " + second + " = " + first / second);
        }
    }
}
