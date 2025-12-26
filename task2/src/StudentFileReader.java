import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class StudentFileReader {

    public static ArrayList<student> readStudentsFromFile(String fileName) {

        ArrayList<student> students = new ArrayList<>();

        try {
            List<String> lines = Files.readAllLines(Paths.get(fileName));

            lines.forEach(line -> {
                String[] parts = line.split(" ");
                String name = parts[0];
                String surname = parts[1];
                int score = Integer.parseInt(parts[2]);

                students.add(new student(name, surname, score));
            });

        } catch (IOException e) {
            System.out.println("File reading error!");
        }

        return students;
    }
}
