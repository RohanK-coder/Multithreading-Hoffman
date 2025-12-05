package multifilereader;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Reader extends Thread {
    private final String filename;

    public Reader(String filename) throws IOException {
        this.filename = filename;
        File f = new File(filename);
        if (!f.exists()) {
            throw new FileNotFoundException("File " + filename + " not found");
        }
        start();
    }

    @Override
    public void run() {
        System.out.println("Processing file:" + filename);
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isEmpty()) {
                    count += line.trim().split("\\s+").length;
                }
            }
            System.out.println(filename + ": " + count);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
