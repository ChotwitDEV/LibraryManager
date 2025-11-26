package util;
import java.io.*;
import java.util.*;

public class FileManager {
    public static List<String> readFromFile(String path) {
        List<String> lines = new ArrayList<>();
        File file = new File(path);
        if (!file.exists()) return lines;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Using File: " + file.getAbsolutePath());
                lines.add(line);
            }
        } catch (IOException e) {
            System.out.println("Unable to read file.: " + path);
        }   
        
        return lines;
    }

    public static void writeToFile(String path, List<String> lines) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Unable to write file.: " + path);
        }

    }

}
