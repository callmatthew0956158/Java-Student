import java.util.Arrays;

public class array {
    public static void main(String[] args) {

        int[] numbers = {1, 2, 3};

        // Make array bigger by 1
        numbers = Arrays.copyOf(numbers, numbers.length + 1);

        // Add new element
        numbers[numbers.length - 1] = 4;

        // Print result
        System.out.println(Arrays.toString(numbers));
    }
}
