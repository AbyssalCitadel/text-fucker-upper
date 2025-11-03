import java.io.File;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) {
        File myObj = new File("fileTest.txt");
        String fileData = "";
        try (Scanner fileReader = new Scanner(myObj)) {
            //For each line in the file, add line to the String to be fucked-up
            while (fileReader.hasNextLine()) {
                String fileContent = fileReader.nextLine();

                fileData = fileData + fileContent;
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        //Remove all spaces from text
        String fuckedUpFile = fileData.replaceAll(" ", "");
        //Add the version without spaces to the file
        try {
            FileWriter myWriter = new FileWriter("fileTest.txt");
            myWriter.write(fuckedUpFile);
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}