import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;

public class MinMaxStreamLambda {

    public static void main(String[] args) {

        int[] numbers = IntStream.generate(() -> new Random().nextInt(100) + 1).limit(10).toArray();

        System.out.println("Array elements:");
        Arrays.stream(numbers).forEach(n -> System.out.print(n + " "));
        int min = Arrays.stream(numbers).min().getAsInt();
        int max = Arrays.stream(numbers).max().getAsInt();

        System.out.println("\n\nMinimum value: " + min);
        System.out.println("Maximum value: " + max);
    }
}
