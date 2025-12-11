import javax.swing.JFileChooser;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Lab_12_File_Away {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(null);

        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Program ending.");
            return;
        }

        File selectedFile = chooser.getSelectedFile();

        int totalLines = 0;
        int totalSpaces = 0;
        int totalWords = 0;
        int totalChars = 0;

        try {
            Scanner fileScan = new Scanner(selectedFile);

            while (fileScan.hasNextLine()) {
                String line = fileScan.nextLine();
                System.out.println(totalLines + ": " + line);

                int spaces = countSpaces(line);
                int chars = line.length();
                int words = spaces + 1;

                totalLines++;
                totalSpaces += spaces;
                totalChars += chars;
                totalWords += words;
            }

            fileScan.close();

            System.out.println("\n--- File Summary ---");
            System.out.println("Lines: " + totalLines);
            System.out.println("Spaces: " + totalSpaces);
            System.out.println("Words: " + totalWords);
            System.out.println("Characters: " + totalChars);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        }
    }

    public static int countSpaces(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == ' ') count++;
        }
        return count;
    }
}

