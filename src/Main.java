import java.util.ArrayList;
import java.util.List;

public class Main {
    static Utils utils = new Utils();

    public static void main(String[] args) {
        int number = 12356;
        utils.Print("Factor tree!");
        utils.Print("the number is: " + number);

        utils.Print(utils.RED + recursiveFactorsGenerator(number));
    }

    public static List<Integer> factorsGenerator(int number) {
        int n = number;
        List<Integer> factors = new ArrayList<>();
         for (int i = 2; i <= n; i++) {
            while (n % i == 0) {
                factors.add(i);
                n /= i;
            }
        }
        return factors;
    }

    public static List<Integer> recursiveFactorsGenerator(int n) {
        List<Integer> factors = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (n % i == 0) {
                factors.add(i);
                factors.addAll(recursiveFactorsGenerator(n/i));
                return factors;
            }
        }
        return factors;
    }

}