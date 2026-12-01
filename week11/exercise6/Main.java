import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;

public class Main {
    public static void main(String[] args) {
        saveImage(args.length > 0 ? args[0] : "file:sample.txt");
    }

    @SuppressWarnings("deprecation")
    public static void saveImage(String imageUrl) {
        if (imageUrl == null || imageUrl.trim().isEmpty()) {
            System.out.println("Error: the URL is empty");
            return;
        }

        URL url;
        try {
            url = new URL(imageUrl);
        } catch (MalformedURLException e) {
            System.out.println("Error: the URL '" + imageUrl + "' is not valid (" + e.getMessage() + ")");
            return;
        }

        String fileName = url.getFile();
        String shortName = fileName.substring(fileName.lastIndexOf("/") + 1);
        if (shortName.isEmpty()) {
            shortName = "downloaded_file";
        }

        File directory = new File("figures");
        if (!directory.exists() && !directory.mkdirs()) {
            System.out.println("Error: can not create the directory 'figures'");
            return;
        }
        String destName = "./figures/" + shortName;
        System.out.println(destName);

        try (InputStream is = url.openStream();
             OutputStream os = new FileOutputStream(destName)) {
            byte[] b = new byte[2048];
            int length;
            while ((length = is.read(b)) != -1) {
                os.write(b, 0, length);
            }
            System.out.println("Saved");
        } catch (FileNotFoundException e) {
            System.out.println("Error: the file was not found (it does not exist on the server "
                    + "or '" + destName + "' can not be written): " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error: the download failed: " + e.getMessage());
        } catch (SecurityException e) {
            System.out.println("Error: the access is denied: " + e.getMessage());
        }
    }
}
