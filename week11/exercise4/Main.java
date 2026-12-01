import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : "inputs/ok.txt";
        divideFromFile(path);
    }

    static void divideFromFile(String path) {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line = reader.readLine();
            if (line == null) {
                System.out.println("Error: the file is empty");
                return;
            }
            String[] parts = line.trim().split("\\s+");
            int first = Integer.parseInt(parts[0]);
            int second = Integer.parseInt(parts[1]);
            System.out.println(first + " / " + second + " = " + first / second);
        } catch (FileNotFoundException e) {
            System.out.println("Error: the file '" + path + "' was not found");
        } catch (NumberFormatException e) {
            System.out.println("Error: the file must contain two integers (" + e.getMessage() + ")");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: two integers are expected, but only one was found");
        } catch (ArithmeticException e) {
            System.out.println("Error: division by zero");
        } catch (IOException e) {
            System.out.println("Error while reading the file: " + e.getMessage());
        }
    }
}
