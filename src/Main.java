import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть фразу: ");
        String input = sc.nextLine();

        String[] result = Arrays.stream(input.split("\\s+"))
                .filter(w -> w.chars().distinct().count() == w.length())
                .toArray(String[]::new);

        System.out.println("Слова з унікальними символами:");
        System.out.println(Arrays.toString(result));
    }
}
