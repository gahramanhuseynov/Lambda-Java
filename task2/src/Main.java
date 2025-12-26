import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<student> students = StudentFileReader.readStudentsFromFile("students.txt");

        System.out.println("Students with grade 5:");
        students.stream().filter(s -> s.getScore() == 5)
                .forEach(System.out::println);

        double average = students.stream()
                .mapToInt(student::getScore)
                .average()
                .orElse(0);

        System.out.println("\nAverage score: " + average);

        long countOfFives = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();

        System.out.println("Number of students with grade 5: " + countOfFives);
    }
}
