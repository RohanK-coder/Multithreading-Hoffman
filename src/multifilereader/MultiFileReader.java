package multifilereader;

import java.io.FileNotFoundException;
import java.io.IOException;


public class MultiFileReader {
    public static void main(String[] args) {
        String[] files = (args != null && args.length > 0)
                ? args
                : new String[] { "file4.txt", "file3.txt", "file1.txt", "file2.txt" };

        for (String fn : files) {
            try {
                new Reader(fn);   // starts thread in constructor
            } catch (FileNotFoundException e) {
                System.out.println(e.getMessage());
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        // No join here
        System.out.println("Done in main !!");
    }

}
